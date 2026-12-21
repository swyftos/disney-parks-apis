package org.picocontainer.monitors;

import org.picocontainer.ComponentMonitor;
import org.picocontainer.MutablePicoContainer;
import org.picocontainer.PicoContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class ComposingMonitor extends AbstractComponentMonitor {
    private Composer[] composers;

    public interface Composer {
        Object compose(PicoContainer picoContainer, Object obj);
    }

    public ComposingMonitor(ComponentMonitor componentMonitor, Composer... composerArr) {
        super(componentMonitor);
        this.composers = composerArr;
    }

    public ComposingMonitor(Composer... composerArr) {
        this.composers = composerArr;
    }

    @Override // org.picocontainer.monitors.AbstractComponentMonitor, org.picocontainer.ComponentMonitor
    public Object noComponentFound(MutablePicoContainer mutablePicoContainer, Object obj) {
        for (Composer composer : this.composers) {
            Object objCompose = composer.compose(mutablePicoContainer, obj);
            if (objCompose != null) {
                return objCompose;
            }
        }
        return super.noComponentFound(mutablePicoContainer, obj);
    }
}
