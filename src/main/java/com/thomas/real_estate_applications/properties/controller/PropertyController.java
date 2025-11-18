        package com.thomas.real_estate_applications.properties.controller;
        
        import com.thomas.real_estate_applications.properties.dtos.PropertyRequestDto;
        import com.thomas.real_estate_applications.properties.dtos.PropertyResponseDto;
        import com.thomas.real_estate_applications.properties.service.CloudinaryService;
        import com.thomas.real_estate_applications.properties.service.PropertyService;
        import com.thomas.real_estate_applications.users.dtos.UserRequestDto;
        import com.thomas.real_estate_applications.users.dtos.UserResponseDto;
        import jakarta.validation.Valid;
        import lombok.RequiredArgsConstructor;
        import org.springframework.http.ResponseEntity;
        import org.springframework.web.bind.annotation.*;
        import org.springframework.web.multipart.MultipartFile;
        import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
        
        import java.io.IOException;
        import java.net.URI;
        import java.util.List;
        
        @RestController
        @RequestMapping("api/v1/properties")
        @RequiredArgsConstructor
        public class PropertyController {
            private final PropertyService propertyService;
            private final CloudinaryService cloudinaryService;

            @PostMapping(consumes = {"multipart/form-data"})
            public ResponseEntity<PropertyResponseDto> createProperty(
                    @RequestPart(value = "property") @Valid PropertyRequestDto requestDto,
                    @RequestPart(value = "images", required = false) MultipartFile[] images) throws IOException {

                if (images != null && images.length > 0) {
                    List<String> uploadedUrls = cloudinaryService.uploadImages(images);
                    requestDto.setImages(uploadedUrls);
                }

                PropertyResponseDto responseDto = propertyService.createProperty(requestDto);

                URI location = ServletUriComponentsBuilder
                        .fromCurrentRequest()
                        .path("/{id}")
                        .buildAndExpand(responseDto.getId())
                        .toUri();

                return ResponseEntity.created(location).body(responseDto);
            }


            @GetMapping("/{id}")
            public ResponseEntity<PropertyResponseDto> getProperty(@PathVariable long id){
                return ResponseEntity.ok(propertyService.getPropertyById(id));
            }
            @GetMapping
            public ResponseEntity<List<PropertyResponseDto>> getAll(){return ResponseEntity.ok(propertyService.getAllProperties());}
            @PutMapping("/{id}")
            public ResponseEntity<PropertyResponseDto> updateProperty(@PathVariable long id,
                                                              @Valid @RequestBody PropertyRequestDto request) {
                return ResponseEntity.ok(propertyService.updateProperty(id, request));
            }
            @DeleteMapping("/{id}")
            public ResponseEntity<Void>deleteProperty(@PathVariable long id){
                propertyService.deleteProperty(id);
                return ResponseEntity.noContent().build();
            }
        
        }
