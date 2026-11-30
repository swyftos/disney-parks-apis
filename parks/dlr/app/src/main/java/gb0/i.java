package gb0;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public interface i {
    public static final i a = new i() { // from class: gb0.h
        @Override // gb0.i
        public final List a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    List<c<?>> a(ComponentRegistrar componentRegistrar);
}
