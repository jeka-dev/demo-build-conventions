package _dev;

import dev.jeka.core.api.system.JkInfo;
import dev.jeka.core.tool.JkJekaVersionRanges;
import dev.jeka.core.tool.JkPostInit;
import dev.jeka.core.tool.KBean;
import dev.jeka.core.tool.builtins.jekasrc.JekasrcKBean;

// Activated by '@build=on' in jeka.properties
class Build extends KBean {

    @JkPostInit(required = true)
    private void postInit(JekasrcKBean jekasrcKBean) {

        // Plugin version compatibility: written in the manifest of the jar
        jekasrcKBean.manifestCustomizers.append(JkJekaVersionRanges.manifestCustomizer(
                JkInfo.getJekaVersion(),
                "https://raw.githubusercontent.com/jeka-dev/demo-build-conventions/master/breaking_versions.txt"));
    }

}
