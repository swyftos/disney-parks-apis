package a9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.Enum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0002\b\u0003\u0018\u00010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"La9/b;", ResidentOffersDataFactory.EMPTY_STRING, "D", "La9/c;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", ResidentOffersDataFactory.EMPTY_STRING, "value", "m", "(Ljava/lang/String;)Ljava/lang/Enum;", "u", "Ljava/lang/Class;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavTypeConverter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavTypeConverter.android.kt\nandroidx/navigation/serialization/InternalAndroidNavType$EnumNullableType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,176:1\n1#2:177\n1310#3,2:178\n*S KotlinDebug\n*F\n+ 1 NavTypeConverter.android.kt\nandroidx/navigation/serialization/InternalAndroidNavType$EnumNullableType\n*L\n86#1:178,2\n*E\n"})
public final class b<D extends Enum<?>> extends c<D> {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final Class<D> type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Class<D> cls) {
        super(cls);
        Intrinsics.checkNotNullParameter(cls, "type");
        if (cls.isEnum()) {
            this.type = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    @Override // kotlin.b2
    @NotNull
    /* JADX INFO: renamed from: b */
    public String getName() {
        String name = this.type.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // kotlin.b2
    @Nullable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public D l(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        D d = null;
        if (Intrinsics.areEqual(value, "null")) {
            return null;
        }
        D[] enumConstants = this.type.getEnumConstants();
        Intrinsics.checkNotNull(enumConstants);
        for (D d2 : enumConstants) {
            D d3 = d2;
            Intrinsics.checkNotNull(d3);
            if (StringsKt.equals(d3.name(), value, true)) {
                d = d2;
                break;
            }
        }
        D d4 = d;
        if (d4 != null) {
            return d4;
        }
        throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.type.getName() + '.');
    }
}
