package bound;
import java.beans.VetolableChangeSupport;
import java.beans.VetoableChangeListener;
import java.beans.PropertyVetoException;

import java.beans.*;

public class BoundPerson {

    private String name;
    private PropertyChangeSupport support;

    public BoundPerson() {
        support = new PropertyChangeSupport(this);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        String oldName = this.name;
        this.name = newName;
        support.firePropertyChange("name", oldName, newName);
    }
}