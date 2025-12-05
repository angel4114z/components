public class AttackComponent implements Component {
    private Entity entity;
    private double attackDamage;
    private int attackCooldown;
    private int currentCooldown;
    
    public AttackComponent(double attackDamage, int attackCooldown) {
        this.attackDamage = attackDamage;
        this.attackCooldown = attackCooldown;
        this.currentCooldown = 0;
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
        // Reducir el cooldown si está activo
        if (currentCooldown > 0) {
            currentCooldown--;
            System.out.println("  [AttackComponent] Enfriando ataque... Cooldown: " + 
                              currentCooldown + " ticks");
        } else {
            System.out.println("  [AttackComponent] Listo para atacar (Daño: " + 
                              String.format("%.1f", attackDamage) + ")");
        }
    }
    
    public boolean attack(Entity target) {
        // Verificar si puede atacar
        if (currentCooldown > 0) {
            System.out.println("  [AttackComponent] " + entity.getName() + 
                              " no puede atacar aún (Cooldown: " + currentCooldown + ")");
            return false;
        }
        
        // Verificar si el objetivo tiene HealthComponent
        if (!target.hasComponent(HealthComponent.class)) {
            System.out.println("  [AttackComponent] " + target.getName() + 
                              " no tiene componente de salud, no puede ser atacado");
            return false;
        }
        
        // Obtener el HealthComponent del objetivo
        HealthComponent targetHealth = target.getComponent(HealthComponent.class);
        
        // Verificar si el objetivo está vivo
        if (!targetHealth.isAlive()) {
            System.out.println("  [AttackComponent] " + target.getName() + 
                              " ya está muerto, no puede ser atacado");
            return false;
        }
        
        // Realizar el ataque
        System.out.println("\n" + entity.getName() + " ataca a " + 
                          target.getName());
        targetHealth.takeDamage(attackDamage);
        
        // Activar cooldown
        currentCooldown = attackCooldown;
        
        return true;
    }
    
    public boolean canAttack() {
        return currentCooldown == 0;
    }
    
    public double getAttackDamage() {
        return attackDamage;
    }
    
    public void setAttackDamage(double attackDamage) {
        this.attackDamage = attackDamage;
    }
    
    public int getCurrentCooldown() {
        return currentCooldown;
    }
}
