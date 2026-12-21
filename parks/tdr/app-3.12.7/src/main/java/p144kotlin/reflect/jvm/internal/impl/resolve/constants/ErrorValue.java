package p144kotlin.reflect.jvm.internal.impl.resolve.constants;

import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import p144kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import p144kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p144kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import p337za.G;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class ErrorValue extends ConstantValue<G> {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final ErrorValue create(String message) {
            C4448t.f(message, "message");
            return new ErrorValueWithMessage(message);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class ErrorValueWithMessage extends ErrorValue {
        private final String message;

        public ErrorValueWithMessage(String message) {
            C4448t.f(message, "message");
            this.message = message;
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
        public String toString() {
            return this.message;
        }

        @Override // p144kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
        public ErrorType getType(ModuleDescriptor module) {
            C4448t.f(module, "module");
            return ErrorUtils.createErrorType(ErrorTypeKind.ERROR_CONSTANT_VALUE, this.message);
        }
    }

    public ErrorValue() {
        super(G.f62060a);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public G getValue() {
        throw new UnsupportedOperationException();
    }
}
