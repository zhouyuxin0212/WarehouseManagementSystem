package warehouse;

import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * 人员基类
 */
public abstract class Person {
    protected String name;
    protected String gender;
    protected String hometown;
    protected Date birthDate;

    public Person(String name, String gender, String hometown, Date birthDate) {
        this.name = name;
        this.gender = gender;
        this.hometown = hometown;
        this.birthDate = birthDate;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getHometown() {
        return hometown;
    }

    public void setHometown(String hometown) {
        this.hometown = hometown;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return "姓名：" + name + ",性别：" + gender + ",籍贯：" + hometown + ",出生日期：" + sdf.format(birthDate);
    }
}