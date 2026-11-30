package ih0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.squareup.moshi.h;
import com.squareup.moshi.v;
import com.squareup.moshi.z;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u001e*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\nB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u0004\u0018\u00010\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u001c\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001c\u0010\u0019\u001a\n \u0010*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lih0/f;", "", "T", "Lkotlin/reflect/KClass;", EADetailsManagerImpl.TYPE, "<init>", "(Lkotlin/reflect/KClass;)V", "", "data", "", "a", "(Ljava/lang/String;)Ljava/util/List;", "values", "b", "(Ljava/util/List;)Ljava/lang/String;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "Ljava/util/logging/Logger;", "logger", "Lcom/squareup/moshi/v;", "Lcom/squareup/moshi/v;", "moshi", "Ljava/lang/reflect/ParameterizedType;", "c", "Ljava/lang/reflect/ParameterizedType;", "listType", "Lcom/squareup/moshi/h;", "d", "Lcom/squareup/moshi/h;", "adapter", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class f<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final v moshi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ParameterizedType listType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final h<List<T>> adapter;

    public f(@NotNull KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, EADetailsManagerImpl.TYPE);
        this.logger = Logger.getLogger("ModalityListTypeConverter");
        v vVarE = new v.b().a(new nk0.b()).e();
        this.moshi = vVarE;
        ParameterizedType parameterizedTypeJ = z.j(List.class, new Type[]{JvmClassMappingKt.getJavaClass(kClass)});
        this.listType = parameterizedTypeJ;
        h<List<T>> hVarD = vVarE.d(parameterizedTypeJ);
        Intrinsics.checkNotNullExpressionValue(hVarD, "adapter(...)");
        this.adapter = hVarD;
    }

    @Nullable
    public final List<T> a(@Nullable String data) {
        if (data != null) {
            return (List) this.adapter.fromJson(data);
        }
        return null;
    }

    @Nullable
    public final String b(@Nullable List<? extends T> values) {
        if (values != null) {
            return this.adapter.toJson(values);
        }
        return null;
    }
}
