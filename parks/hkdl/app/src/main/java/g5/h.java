package g5;

import com.baidu.location.LocationClient;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ln0.a0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lg5/h;", "Lc5/a0;", "Lg5/f;", "<init>", "()V", "", "value", "Lf5/h;", "f", "(Ljava/lang/Object;)Lf5/h;", "", "name", "Lg5/c;", "mutablePreferences", "", "d", "(Ljava/lang/String;Lf5/h;Lg5/c;)V", "Ljava/io/InputStream;", "input", "c", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "g", "(Lg5/f;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "()Lg5/f;", "defaultValue", "datastore-preferences-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferencesFileSerializer.jvmAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesFileSerializer.jvmAndroid.kt\nandroidx/datastore/preferences/core/PreferencesFileSerializer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,114:1\n215#2,2:115\n*S KotlinDebug\n*F\n+ 1 PreferencesFileSerializer.jvmAndroid.kt\nandroidx/datastore/preferences/core/PreferencesFileSerializer\n*L\n50#1:115,2\n*E\n"})
public final class h implements a0<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f15882a = new h();

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15883a;

        static {
            int[] iArr = new int[f5.h.b.values().length];
            try {
                iArr[f5.h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f5.h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f5.h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f5.h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[f5.h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[f5.h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[f5.h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[f5.h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[f5.h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f15883a = iArr;
        }
    }

    private h() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void d(String name, f5.h value, c mutablePreferences) throws NoWhenBranchMatchedException, ln0.d {
        f5.h.b bVarG0 = value.g0();
        switch (bVarG0 == null ? -1 : a.f15883a[bVarG0.ordinal()]) {
            case -1:
                throw new ln0.d("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                mutablePreferences.k(i.a(name), Boolean.valueOf(value.W()));
                return;
            case 2:
                mutablePreferences.k(i.d(name), Float.valueOf(value.b0()));
                return;
            case 3:
                mutablePreferences.k(i.c(name), Double.valueOf(value.Z()));
                return;
            case 4:
                mutablePreferences.k(i.e(name), Integer.valueOf(value.c0()));
                return;
            case 5:
                mutablePreferences.k(i.f(name), Long.valueOf(value.d0()));
                return;
            case 6:
                f.a<String> aVarG = i.g(name);
                String strE0 = value.e0();
                Intrinsics.checkNotNullExpressionValue(strE0, "value.string");
                mutablePreferences.k(aVarG, strE0);
                return;
            case 7:
                f.a<Set<String>> aVarH = i.h(name);
                List<String> listS = value.f0().S();
                Intrinsics.checkNotNullExpressionValue(listS, "value.stringSet.stringsList");
                mutablePreferences.k(aVarH, CollectionsKt.toSet(listS));
                return;
            case 8:
                f.a<byte[]> aVarB = i.b(name);
                byte[] bArrT = value.X().t();
                Intrinsics.checkNotNullExpressionValue(bArrT, "value.bytes.toByteArray()");
                mutablePreferences.k(aVarB, bArrT);
                return;
            case LocationClient.LOC_DIAGNOSTIC_TYPE_FAIL_UNKNOWN /* 9 */:
                throw new ln0.d("Value not set.", null, 2, null);
        }
    }

    private final f5.h f(Object value) {
        if (value instanceof Boolean) {
            f5.h hVarBuild = f5.h.h0().u(((Boolean) value).booleanValue()).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild, "newBuilder().setBoolean(value).build()");
            return hVarBuild;
        }
        if (value instanceof Float) {
            f5.h hVarBuild2 = f5.h.h0().x(((Number) value).floatValue()).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild2, "newBuilder().setFloat(value).build()");
            return hVarBuild2;
        }
        if (value instanceof Double) {
            f5.h hVarBuild3 = f5.h.h0().w(((Number) value).doubleValue()).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild3, "newBuilder().setDouble(value).build()");
            return hVarBuild3;
        }
        if (value instanceof Integer) {
            f5.h hVarBuild4 = f5.h.h0().y(((Number) value).intValue()).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild4, "newBuilder().setInteger(value).build()");
            return hVarBuild4;
        }
        if (value instanceof Long) {
            f5.h hVarBuild5 = f5.h.h0().z(((Number) value).longValue()).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild5, "newBuilder().setLong(value).build()");
            return hVarBuild5;
        }
        if (value instanceof String) {
            f5.h hVarBuild6 = f5.h.h0().C((String) value).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild6, "newBuilder().setString(value).build()");
            return hVarBuild6;
        }
        if (value instanceof Set) {
            f5.h.a aVarH0 = f5.h.h0();
            f5.g.a aVarT = f5.g.T();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            f5.h hVarBuild7 = aVarH0.D(aVarT.u((Set) value)).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild7, "newBuilder()\n           …                 .build()");
            return hVarBuild7;
        }
        if (value instanceof byte[]) {
            f5.h hVarBuild8 = f5.h.h0().v(androidx.datastore.preferences.protobuf.g.f((byte[]) value)).build();
            Intrinsics.checkNotNullExpressionValue(hVarBuild8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return hVarBuild8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + value.getClass().getName());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ln0.a0
    public Object c(InputStream inputStream, Continuation<? super f> continuation) throws NoWhenBranchMatchedException, IOException {
        f5.f fVarA = f5.d.INSTANCE.a(inputStream);
        c cVarB = g.b(new f.b[0]);
        Map<String, f5.h> mapQ = fVarA.Q();
        Intrinsics.checkNotNullExpressionValue(mapQ, "preferencesProto.preferencesMap");
        for (Map.Entry<String, f5.h> entry : mapQ.entrySet()) {
            String key = entry.getKey();
            f5.h value = entry.getValue();
            h hVar = f15882a;
            Intrinsics.checkNotNullExpressionValue(key, "name");
            Intrinsics.checkNotNullExpressionValue(value, "value");
            hVar.d(key, value, cVarB);
        }
        return cVarB.e();
    }

    @Override // ln0.a0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f a() {
        return g.a();
    }

    @Override // ln0.a0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object b(f fVar, OutputStream outputStream, Continuation<? super Unit> continuation) throws IOException {
        Map<f.a<?>, Object> mapA = fVar.a();
        f5.f.a aVarT = f5.f.T();
        for (Map.Entry<f.a<?>, Object> entry : mapA.entrySet()) {
            aVarT.u(entry.getKey().getName(), f(entry.getValue()));
        }
        aVarT.build().i(outputStream);
        return Unit.INSTANCE;
    }
}
