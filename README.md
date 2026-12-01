# a template for creating rsm addons

how to use:  
clone rsm
.\gradlew build
.\gradlew publishToMavenLocal  
now rsm is in ur local maven, u can access all its classes and do wtv with ur addon   

# Mixins
If you wish to use mixins see the mixin branch, as the setup is different.
  
command stuff  
the command for addons is `addon  
u can do  
- `addon load <?addon>
- `addon reload <?addon>
- `addon list
- `addon unload <?addon> (you will need to unload the addon before updating it in the folder)  
  
the addon directory is ".minecraft\config\rsm\addons"
