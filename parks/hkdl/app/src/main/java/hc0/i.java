package hc0;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface i {
    public static final i a = new i() { // from class: hc0.h
        @Override // hc0.i
        public final List a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    List<c<?>> a(ComponentRegistrar componentRegistrar);
}
