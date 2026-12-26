
package com.fra.edgeback;

import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface;

public class FRAEdgeBackModule extends XposedModule {

    @Override
    public void onModuleLoaded(ModuleLoadedParam param) {
        log(
            android.util.Log.INFO,
            "FRAEdgeBack",
            "FRA EdgeBack X loaded"
        );
    }

    @Override
    public void onPackageLoaded(PackageLoadedParam param) {
        if (!"com.android.systemui".equals(param.getPackageName())) {
            return;
        }

        log(
            android.util.Log.INFO,
            "FRAEdgeBack",
            "SystemUI detected"
        );
    }
}
