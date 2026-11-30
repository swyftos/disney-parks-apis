package kotlin.reflect.jvm.internal;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u000fB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/reflect/jvm/internal/KPropertyNImpl;", "V", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "_getter", "Lkotlin/Lazy;", "Lkotlin/reflect/jvm/internal/KPropertyNImpl$Getter;", "getter", "getGetter", "()Lkotlin/reflect/jvm/internal/KPropertyNImpl$Getter;", "Getter", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class KPropertyNImpl<V> extends KPropertyImpl<V> {

    @NotNull
    private final Lazy<Getter<V>> _getter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KPropertyNImpl(@NotNull KDeclarationContainerImpl kDeclarationContainerImpl, @NotNull PropertyDescriptor propertyDescriptor) {
        super(kDeclarationContainerImpl, propertyDescriptor);
        Intrinsics.checkNotNullParameter(kDeclarationContainerImpl, "container");
        Intrinsics.checkNotNullParameter(propertyDescriptor, "descriptor");
        this._getter = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0(this) { // from class: kotlin.reflect.jvm.internal.KPropertyNImpl$$Lambda$0
            private final KPropertyNImpl arg$0;

            {
                this.arg$0 = this;
            }

            public Object invoke() {
                return KPropertyNImpl._getter$lambda$0(this.arg$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Getter _getter$lambda$0(KPropertyNImpl kPropertyNImpl) {
        return new Getter(kPropertyNImpl);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/KPropertyNImpl$Getter;", "V", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Getter;", "property", "Lkotlin/reflect/jvm/internal/KPropertyNImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KPropertyNImpl;)V", "getProperty", "()Lkotlin/reflect/jvm/internal/KPropertyNImpl;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Getter<V> extends KPropertyImpl.Getter<V> {

        @NotNull
        private final KPropertyNImpl<V> property;

        /* JADX WARN: Multi-variable type inference failed */
        public Getter(@NotNull KPropertyNImpl<? extends V> kPropertyNImpl) {
            Intrinsics.checkNotNullParameter(kPropertyNImpl, "property");
            this.property = kPropertyNImpl;
        }

        @Override // kotlin.reflect.jvm.internal.KPropertyImpl.Accessor
        @NotNull
        public KPropertyNImpl<V> getProperty() {
            return this.property;
        }
    }

    @Override // kotlin.reflect.jvm.internal.KPropertyImpl
    @NotNull
    public Getter<V> getGetter() {
        return (Getter) this._getter.getValue();
    }
}
