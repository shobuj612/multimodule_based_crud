package com.primax.common.commonlookuputills;

import com.primax.common.constants.ApiMessageConstants;
import com.primax.common.response.CommonResponse;
import org.springframework.stereotype.Component;

@Component
public class CommonLookUpUtils  implements ApiMessageConstants {
    // this is for the server measage
    public CommonResponse generateSuccessResponse(Object object,String... message){
        CommonResponse response=new CommonResponse();
        response.setStatus(true);
        response.setObject(object);
     if(message.length >1 && message[0]!=null && message[1] !=null){
       response.setMessage(message[0]);
       response.setMessageBn(message[1]);
     }
     return response;
    }
    // this is the method to generate the error in the database
    public CommonResponse generateErrorResponse(Object data,String... message){
        CommonResponse response=new CommonResponse();
        response.setStatus(false);
        response.setObject(data);
        if(message.length > 1 && message[0] !=null && message[1] !=null){
            response.setMessage(message[0]);
            response.setMessageBn(message[1]);
        }
        return response;
    }
    // this is  another method to find the error in the database
    // "uk" means the unique key violation constraints
    // "fk" means the foreign key violation constraints
    // "re" means the relational key constraints violation
    // this will he check database constraint .if any constraint found then it will show the error
     public  CommonResponse generateErrorResponse(Exception e){
       CommonResponse response=new CommonResponse();
       response.setStatus(false);
       String messageType=getMessageType(e.getMessage());
       if(messageType.equals("uk") || messageType.equals("re")){
           response.setMessage(data_already_exist);
           response.setMessageBn(deleted_failed_in_bn);
       } else if (messageType.equals("fk")) {
           response.setMessage(child_record_found);
           response.setMessageBn(child_record_found_bn);
           
       }
       else {
               response.setMessage(e.getMessage());
       }
        return  response;
    }
   // this is the method to find the error from the database
   public String getMessageType(String message){
       System.out.println("12> "+message);
       if(message !=null && message.length() > 55){
        return  message.substring(52,54);
       }
       return "";
   }

}
