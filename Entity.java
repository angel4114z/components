import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Entity {
    private String name;
    private Map<Class<? extends Component>, Component> components;
    
    public Entity(String name) {
        this.name = name;
        this.components = new HashMap<>();
    }
    
    public String getName() {
        return name;
    }
    
    public void addComponent(Component component) {
        component.setEntity(this);
        components.put(component.getClass(), component);
        System.out.println("[" + name + "] Componente agregado: " + component.getClass().getSimpleName());
    }
    
    @SuppressWarnings("unchecked")
    public <T extends Component> T getComponent(Class<T> componentClass) {
        return (T) components.get(componentClass);
    }
    
    public boolean hasComponent(Class<? extends Component> componentClass) {
        return components.containsKey(componentClass);
    }
    
    public void update() {
        System.out.println("\nActualizando " + name);
        for (Component component : components.values()) {
            component.update();
        }
    }
    
    public List<Component> getAllComponents() {
        return new ArrayList<>(components.values());
    }
}
