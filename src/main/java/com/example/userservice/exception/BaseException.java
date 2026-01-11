package com.example.userservice.exception;

public class BaseException extends RuntimeException{
public BaseException(){


}
public BaseException(ErrorMessage errorMessage){
    super(errorMessage.prepareErrorMessage());
}
}
