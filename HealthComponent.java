
public class HealthComponent implements Component {
    private Entity entity;
    private double currentHealth;
    private double maxHealth;
    private double regenerationRate;
    
    public HealthComponent(double maxHealth, double regenerationRate) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.regenerationRate = regenerationRate;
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
        // Regenerar vida si no está al máximo
        if (currentHealth < maxHealth && currentHealth > 0) {
            currentHealth = Math.min(currentHealth + regenerationRate, maxHealth);
            System.out.println("  [HealthComponent] Regenerando vida... Salud: " + 
                              String.format("%.1f", currentHealth) + "/" + 
                              String.format("%.1f", maxHealth));
        } else if (currentHealth > 0) {
            System.out.println("  [HealthComponent] Salud: " + 
                              String.format("%.1f", currentHealth) + "/" + 
                              String.format("%.1f", maxHealth) + " (Máxima)");
        } else {
            System.out.println("  [HealthComponent] Muerto Salud: 0/" + 
                              String.format("%.1f", maxHealth));
        }
    }
    
    public void takeDamage(double damage) {
        if (currentHealth > 0) {
            currentHealth = Math.max(0, currentHealth - damage);
            System.out.println("  [HealthComponent] " + entity.getName() + 
                              " recibe " + String.format("%.1f", damage) + 
                              " de daño. Salud restante: " + 
                              String.format("%.1f", currentHealth));
            
            if (currentHealth <= 0) {
                System.out.println("  [HealthComponent] ¡" + entity.getName() + " ha muerto!");
            }
        }
    }
    
    public void heal(double amount) {
        if (currentHealth > 0) {
            double oldHealth = currentHealth;
            currentHealth = Math.min(currentHealth + amount, maxHealth);
            System.out.println("  [HealthComponent] Curado por " + 
                              String.format("%.1f", currentHealth - oldHealth) + 
                              " puntos. Salud: " + 
                              String.format("%.1f", currentHealth) + "/" + 
                              String.format("%.1f", maxHealth));
        }
    }
    
    public boolean isAlive() {
        return currentHealth > 0;
    }
    
    public double getCurrentHealth() {
        return currentHealth;
    }
    
    public double getMaxHealth() {
        return maxHealth;
    }
    
    public void setCurrentHealth(double health) {
        this.currentHealth = Math.max(0, Math.min(health, maxHealth));
    }
}
