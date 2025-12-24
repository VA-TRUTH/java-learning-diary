import java.util.Scanner;

public class PhoneNumberDesensitization {
    // 接收用户输入
    public String getInputPhoneNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("请用户输入11位手机号：");
        return scanner.next();
    }
    // 校验手机号长度
    public boolean validatePhoneNumber(String phoneNumber){
        return phoneNumber != null && phoneNumber.length() == 11;
    }
    // 手机号脱敏处理
    public String desensitizePhoneNumber(String phoneNumber){
        String prefix = phoneNumber.substring(0,3);
        String suffix = phoneNumber.substring(7);
        return prefix + "****" + suffix;
    }
    // 执行程序
    public void run(){
        String phone = getInputPhoneNumber();
        if(validatePhoneNumber(phone)) {
            String desensitizedPhone = desensitizePhoneNumber(phone);
            System.out.println("脱敏后的手机号：" + desensitizedPhone);
        }else {
            System.out.println("手机号格式错误");
        }
    }

    public static void main(String[] args){
        new PhoneNumberDesensitization().run();
    }
}