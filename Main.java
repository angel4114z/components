
public class Main {
    
    public static void main(String[] args) {

        Entity player = new Entity("Jugador");
        Entity enemy = new Entity("Enemigo");
        Entity npc = new Entity("NPC");
        
        System.out.println("crear y configurar entidades y componentes\n");
        

        // Agregar componentes al jugador        
        player.addComponent(new MovementComponent(0, 0, 1.5, 0.5));
        player.addComponent(new HealthComponent(100, 2.0)); // 100 HP, regenera 2 por tick
        player.addComponent(new AttackComponent(15, 3)); // 15 de daño, cooldown de 3 ticks
        
        // Agregar componentes al enemigo
        enemy.addComponent(new MovementComponent(50, 50, -1.0, -0.5));
        enemy.addComponent(new HealthComponent(80, 1.0)); // 80 HP, regenera 1 por tick
        enemy.addComponent(new AttackComponent(20, 2)); // 20 de daño, cooldown de 2 ticks
        
        // Agregar componentes al NPC (solo movimiento)
        npc.addComponent(new MovementComponent(25, 25, 0.5, 0.5));
        
        System.out.println("simular ticks de actualización y combate\n");
        
        // Simular varios ticks de actualización
        for (int tick = 1; tick <= 10; tick++) {
            System.out.println("\ntick #" + tick);
            
            // Actualizar todas las entidades
            player.update();
            enemy.update();
            npc.update();
                 
            // Simular combate entre jugador y enemigo
            if (tick % 2 == 0) { // El jugador ataca en ticks pares
                System.out.println("combate entre jugador y enemigo");
                AttackComponent playerAttack = player.getComponent(AttackComponent.class);
                if (playerAttack != null && playerAttack.canAttack()) {
                    playerAttack.attack(enemy);
                }
            }
            
            if (tick % 3 == 0) { // El enemigo ataca en ticks múltiplos de 3
                System.out.println("combate entre enemigo y jugador");
                AttackComponent enemyAttack = enemy.getComponent(AttackComponent.class);
                if (enemyAttack != null && enemyAttack.canAttack()) {
                    enemyAttack.attack(player);
                }
            }
            
            // Verificar si alguna entidad ha muerto
            HealthComponent playerHealth = player.getComponent(HealthComponent.class);
            HealthComponent enemyHealth = enemy.getComponent(HealthComponent.class);
            
            if (playerHealth != null && !playerHealth.isAlive()) {
                System.out.println("El jugador ha muerto.");
                break;
            }
            
            if (enemyHealth != null && !enemyHealth.isAlive()) {
                System.out.println("El enemigo ha muerto.");
                System.out.println("El jugador gana el combate.");
                break;
            }
            
        }
        
        System.out.println("\nFin de la simulación.");
        
        // Mostrar estado final
        System.out.println("\n Estado final de las entidades:");
        System.out.println("Jugador - Componentes activos: " + player.getAllComponents().size());
        System.out.println("Enemigo - Componentes activos: " + enemy.getAllComponents().size());
        System.out.println("NPC - Componentes activos: " + npc.getAllComponents().size());
    }
}
