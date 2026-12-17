
package com.zen.client.modules;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    private final List<Module> modules = new ArrayList<>();

    public void register(Module module) {
        modules.add(module);
    }

    public List<Module> getModules() {
        return List.copyOf(modules);
    }

    public List<Module> getModulesByCategory(Category category) {
        return modules.stream()
            .filter(module -> module.getCategory() == category)
            .toList();
    }

    public Module getModule(String name) {
        return modules.stream()
            .filter(module -> module.getName()
                .equalsIgnoreCase(name))
            .findFirst()
            .orElse(null);
    }

    public void toggle(String name) {
        Module module = getModule(name);

        if (module != null) {
            module.toggle();
        }
    }
}

