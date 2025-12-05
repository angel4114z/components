
public class MovementComponent implements Component {
    private Entity entity;
    private double x;
    private double y;
    private double velocityX;
    private double velocityY;
   
    public MovementComponent(double x, double y, double velocityX, double velocityY) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }
    
    @Override
    public void setEntity(Entity entity) {
        this.entity = entity;
    }
    
    @Override
    public Entity getEntity() {
        return entity;
    }
    
    @Override
    public void update() {
        // Actualizar posición
        x += velocityX;
        y += velocityY;
        
        System.out.println("  [MovementComponent] Posición actualizada: (" + 
                          String.format("%.2f", x) + ", " + 
                          String.format("%.2f", y) + ")");
    }
    
    
    public double getX() {
        return x;
    }
    

    public double getY() {
        return y;
    }
    
    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public void setVelocity(double velocityX, double velocityY) {
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }
    
    public double getVelocityX() {
        return velocityX;
    }
    
    public double getVelocityY() {
        return velocityY;
    }
}
