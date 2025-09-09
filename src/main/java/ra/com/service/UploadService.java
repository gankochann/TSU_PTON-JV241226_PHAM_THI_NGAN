package ra.com.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class UploadService {
    @Autowired
    private Cloudinary cloudinary;
    public String upload(MultipartFile file){
        String originalFileName = file.getOriginalFilename();

        if(originalFileName != null && !originalFileName.isEmpty() && file.getOriginalFilename().contains(".")){
            originalFileName = originalFileName.substring(0,originalFileName.lastIndexOf("."));
        }

        Map cloudinaryparams = ObjectUtils.asMap("public_id" , originalFileName);
        Map cloudinaryResult = null;

        try {
            cloudinaryResult = cloudinary.uploader().upload(file.getBytes() , cloudinaryparams);

        }catch (Exception e){
            e.printStackTrace();
        }

        return cloudinaryResult.get("url").toString();
    }
}
