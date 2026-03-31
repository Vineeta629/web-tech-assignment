package beaninfo;
import java.beans.VetoableChangeSupport;
import java.beans.VetoableChangeListener;
import java.beans.PropertyVetoException;


import java.beans.*;

public class PersonBeanInfo extends SimpleBeanInfo {

    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            PropertyDescriptor name = new PropertyDescriptor("name", beans.Person.class);
            PropertyDescriptor age = new PropertyDescriptor("age", beans.Person.class);

            return new PropertyDescriptor[]{name, age};
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}