package p327z0;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.AbstractC2283g;
import com.densowave.qrdecodelib.BuildConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.z;
import p314y0.c;
import p314y0.d;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: PreferencesFileSerializer.jvmAndroid.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lz0/h;", "Lv0/z;", "Lz0/f;", "<init>", "()V", "", "value", "Ly0/e;", "f", "(Ljava/lang/Object;)Ly0/e;", "", "name", "Lz0/c;", "mutablePreferences", "Lza/G;", "d", "(Ljava/lang/String;Ly0/e;Lz0/c;)V", "Ljava/io/InputStream;", "input", "b", "(Ljava/io/InputStream;LCa/e;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "g", "(Lz0/f;Ljava/io/OutputStream;LCa/e;)Ljava/lang/Object;", "e", "()Lz0/f;", "defaultValue", "datastore-preferences-core_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class h implements z<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f61244a = new h();

    /* JADX INFO: compiled from: PreferencesFileSerializer.jvmAndroid.kt */
    @Metadata(k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61245a;

        static {
            int[] iArr = new int[e.b.values().length];
            try {
                iArr[e.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[e.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[e.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f61245a = iArr;
        }
    }

    private h() {
    }

    private final void d(String name, e value, c mutablePreferences) throws CorruptionException {
        e.b bVarH0 = value.h0();
        switch (bVarH0 == null ? -1 : a.f61245a[bVarH0.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                mutablePreferences.k(i.a(name), Boolean.valueOf(value.Y()));
                return;
            case 2:
                mutablePreferences.k(i.d(name), Float.valueOf(value.c0()));
                return;
            case 3:
                mutablePreferences.k(i.c(name), Double.valueOf(value.b0()));
                return;
            case 4:
                mutablePreferences.k(i.e(name), Integer.valueOf(value.d0()));
                return;
            case 5:
                mutablePreferences.k(i.f(name), Long.valueOf(value.e0()));
                return;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                f.a<String> aVarG = i.g(name);
                String strF0 = value.f0();
                C4448t.e(strF0, "value.string");
                mutablePreferences.k(aVarG, strF0);
                return;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                f.a<Set<String>> aVarH = i.h(name);
                List<String> listU = value.g0().U();
                C4448t.e(listU, "value.stringSet.stringsList");
                mutablePreferences.k(aVarH, C4423q.g1(listU));
                return;
            case e.BYTES_FIELD_NUMBER /* 8 */:
                f.a<byte[]> aVarB = i.b(name);
                byte[] bArrY = value.Z().y();
                C4448t.e(bArrY, "value.bytes.toByteArray()");
                mutablePreferences.k(aVarB, bArrY);
                return;
            case 9:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    private final e f(Object value) {
        if (value instanceof Boolean) {
            e eVarBuild = e.i0().x(((Boolean) value).booleanValue()).build();
            C4448t.e(eVarBuild, "newBuilder().setBoolean(value).build()");
            return eVarBuild;
        }
        if (value instanceof Float) {
            e eVarBuild2 = e.i0().A(((Number) value).floatValue()).build();
            C4448t.e(eVarBuild2, "newBuilder().setFloat(value).build()");
            return eVarBuild2;
        }
        if (value instanceof Double) {
            e eVarBuild3 = e.i0().z(((Number) value).doubleValue()).build();
            C4448t.e(eVarBuild3, "newBuilder().setDouble(value).build()");
            return eVarBuild3;
        }
        if (value instanceof Integer) {
            e eVarBuild4 = e.i0().B(((Number) value).intValue()).build();
            C4448t.e(eVarBuild4, "newBuilder().setInteger(value).build()");
            return eVarBuild4;
        }
        if (value instanceof Long) {
            e eVarBuild5 = e.i0().C(((Number) value).longValue()).build();
            C4448t.e(eVarBuild5, "newBuilder().setLong(value).build()");
            return eVarBuild5;
        }
        if (value instanceof String) {
            e eVarBuild6 = e.i0().E((String) value).build();
            C4448t.e(eVarBuild6, "newBuilder().setString(value).build()");
            return eVarBuild6;
        }
        if (value instanceof Set) {
            e.a aVarI0 = e.i0();
            d.a aVarV = d.V();
            C4448t.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            e eVarBuild7 = aVarI0.F(aVarV.x((Set) value)).build();
            C4448t.e(eVarBuild7, "newBuilder()\n           …                 .build()");
            return eVarBuild7;
        }
        if (value instanceof byte[]) {
            e eVarBuild8 = e.i0().y(AbstractC2283g.i((byte[]) value)).build();
            C4448t.e(eVarBuild8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return eVarBuild8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + value.getClass().getName());
    }

    @Override // p275v0.z
    public Object b(InputStream inputStream, Ca.e<? super f> eVar) throws IOException {
        c cVarA = p314y0.a.INSTANCE.a(inputStream);
        c cVarB = g.b(new f.b[0]);
        Map<String, e> mapS = cVarA.S();
        C4448t.e(mapS, "preferencesProto.preferencesMap");
        for (Map.Entry<String, e> entry : mapS.entrySet()) {
            String name = entry.getKey();
            e value = entry.getValue();
            h hVar = f61244a;
            C4448t.e(name, "name");
            C4448t.e(value, "value");
            hVar.d(name, value, cVarB);
        }
        return cVarB.e();
    }

    @Override // p275v0.z
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f c() {
        return g.a();
    }

    @Override // p275v0.z
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object a(f fVar, OutputStream outputStream, Ca.e<? super G> eVar) throws IOException {
        Map<f.a<?>, Object> mapA = fVar.a();
        c.a aVarV = c.V();
        for (Map.Entry<f.a<?>, Object> entry : mapA.entrySet()) {
            aVarV.x(entry.getKey().getName(), f(entry.getValue()));
        }
        aVarV.build().j(outputStream);
        return G.f62060a;
    }
}
