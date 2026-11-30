package kotlin.reflect.jvm.internal.impl.types.checker;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class TypeRefinementSupport {
    private final boolean isEnabled;

    public static final class Enabled extends TypeRefinementSupport {
        private final KotlinTypeRefiner typeRefiner;

        public final KotlinTypeRefiner getTypeRefiner() {
            return this.typeRefiner;
        }
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }
}
