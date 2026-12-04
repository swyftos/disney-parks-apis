package kotlin;

import Ua.s;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b&\u0018\u0000 \u0018*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006\u001d\u001e\u001f !\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH¦\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0016¨\u0006#"}, d2 = {"LO1/z;", "T", "", "", "isNullableAllowed", "<init>", "(Z)V", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "f", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "a", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Ljava/lang/String;)Ljava/lang/Object;", "d", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "Z", "c", "()Z", "b", "Ljava/lang/String;", "name", "l", "m", "n", "o", "p", "q", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public abstract class z<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z<Integer> f3566d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z<Integer> f3567e = new i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z<int[]> f3568f = new e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final z<Long> f3569g = new h();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final z<long[]> f3570h = new g();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z<Float> f3571i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z<float[]> f3572j = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z<Boolean> f3573k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z<boolean[]> f3574l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z<String> f3575m = new k();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final z<String[]> f3576n = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isNullableAllowed;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String name = "nav_type";

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$a", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;[Z)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)[Z", "h", "(Ljava/lang/String;)[Z", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class a extends z<boolean[]> {
        a() {
            super(true);
        }

        @Override // kotlin.z
        public String b() {
            return "boolean[]";
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean[] a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (boolean[]) bundle.get(key);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean[] h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, boolean[] value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putBooleanArray(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$b", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;Z)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "h", "(Ljava/lang/String;)Ljava/lang/Boolean;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class b extends z<Boolean> {
        b() {
            super(false);
        }

        @Override // kotlin.z
        public String b() {
            return "boolean";
        }

        @Override // kotlin.z
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Boolean bool) {
            i(bundle, str, bool.booleanValue());
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Boolean a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (Boolean) bundle.get(key);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean h(String value) {
            boolean z4;
            t.f(value, "value");
            if (t.a(value, "true")) {
                z4 = true;
            } else {
                if (!t.a(value, "false")) {
                    throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                }
                z4 = false;
            }
            return Boolean.valueOf(z4);
        }

        public void i(Bundle bundle, String key, boolean value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putBoolean(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$c", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;[F)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)[F", "h", "(Ljava/lang/String;)[F", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class c extends z<float[]> {
        c() {
            super(true);
        }

        @Override // kotlin.z
        public String b() {
            return "float[]";
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public float[] a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (float[]) bundle.get(key);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public float[] h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, float[] value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putFloatArray(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$d", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;F)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Float;", "h", "(Ljava/lang/String;)Ljava/lang/Float;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class d extends z<Float> {
        d() {
            super(false);
        }

        @Override // kotlin.z
        public String b() {
            return "float";
        }

        @Override // kotlin.z
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Float f5) {
            i(bundle, str, f5.floatValue());
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Float a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return (Float) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Float h(String value) {
            t.f(value, "value");
            return Float.valueOf(Float.parseFloat(value));
        }

        public void i(Bundle bundle, String key, float value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putFloat(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$e", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;[I)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)[I", "h", "(Ljava/lang/String;)[I", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class e extends z<int[]> {
        e() {
            super(true);
        }

        @Override // kotlin.z
        public String b() {
            return "integer[]";
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int[] a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (int[]) bundle.get(key);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int[] h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, int[] value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putIntArray(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$f", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;I)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "h", "(Ljava/lang/String;)Ljava/lang/Integer;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class f extends z<Integer> {
        f() {
            super(false);
        }

        @Override // kotlin.z
        public String b() {
            return "integer";
        }

        @Override // kotlin.z
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Integer num) {
            i(bundle, str, num.intValue());
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return (Integer) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer h(String value) {
            int i5;
            t.f(value, "value");
            if (s.N(value, "0x", false, 2, (Object) null)) {
                String strSubstring = value.substring(2);
                t.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                i5 = Integer.parseInt(strSubstring, Ua.a.a(16));
            } else {
                i5 = Integer.parseInt(value);
            }
            return Integer.valueOf(i5);
        }

        public void i(Bundle bundle, String key, int value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putInt(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$g", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;[J)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)[J", "h", "(Ljava/lang/String;)[J", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class g extends z<long[]> {
        g() {
            super(true);
        }

        @Override // kotlin.z
        public String b() {
            return "long[]";
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public long[] a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (long[]) bundle.get(key);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, long[] value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putLongArray(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$h", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "h", "(Ljava/lang/String;)Ljava/lang/Long;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class h extends z<Long> {
        h() {
            super(false);
        }

        @Override // kotlin.z
        public String b() {
            return "long";
        }

        @Override // kotlin.z
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Long l5) {
            i(bundle, str, l5.longValue());
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Long a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return (Long) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Long h(String value) {
            String strSubstring;
            long j5;
            t.f(value, "value");
            if (s.y(value, "L", false, 2, (Object) null)) {
                strSubstring = value.substring(0, value.length() - 1);
                t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = value;
            }
            if (s.N(value, "0x", false, 2, (Object) null)) {
                String strSubstring2 = strSubstring.substring(2);
                t.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                j5 = Long.parseLong(strSubstring2, Ua.a.a(16));
            } else {
                j5 = Long.parseLong(strSubstring);
            }
            return Long.valueOf(j5);
        }

        public void i(Bundle bundle, String key, long value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putLong(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0097\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$i", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;I)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "h", "(Ljava/lang/String;)Ljava/lang/Integer;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class i extends z<Integer> {
        i() {
            super(false);
        }

        @Override // kotlin.z
        public String b() {
            return "reference";
        }

        @Override // kotlin.z
        public /* bridge */ /* synthetic */ void f(Bundle bundle, String str, Integer num) {
            i(bundle, str, num.intValue());
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            Object obj = bundle.get(key);
            if (obj != null) {
                return (Integer) obj;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer h(String value) {
            int i5;
            t.f(value, "value");
            if (s.N(value, "0x", false, 2, (Object) null)) {
                String strSubstring = value.substring(2);
                t.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                i5 = Integer.parseInt(strSubstring, Ua.a.a(16));
            } else {
                i5 = Integer.parseInt(value);
            }
            return Integer.valueOf(i5);
        }

        public void i(Bundle bundle, String key, int value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putInt(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"O1/z$j", "LO1/z;", "", "", "Landroid/os/Bundle;", "bundle", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "h", "(Ljava/lang/String;)[Ljava/lang/String;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class j extends z<String[]> {
        j() {
            super(true);
        }

        @Override // kotlin.z
        public String b() {
            return "string[]";
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public String[] a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (String[]) bundle.get(key);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String[] h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, String[] value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putStringArray(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"O1/z$k", "LO1/z;", "", "Landroid/os/Bundle;", "bundle", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "h", "(Ljava/lang/String;)Ljava/lang/String;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class k extends z<String> {
        k() {
            super(true);
        }

        @Override // kotlin.z
        public String b() {
            return "string";
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public String a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (String) bundle.get(key);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public String h(String value) {
            t.f(value, "value");
            return value;
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, String value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            bundle.putString(key, value);
        }
    }

    /* JADX INFO: renamed from: O1.z$l, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0011R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0011R\"\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0011R\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0011¨\u0006$"}, d2 = {"LO1/z$l;", "", "<init>", "()V", "", "type", "packageName", "LO1/z;", "a", "(Ljava/lang/String;Ljava/lang/String;)LO1/z;", "value", "b", "(Ljava/lang/String;)LO1/z;", "c", "(Ljava/lang/Object;)LO1/z;", "", "BoolArrayType", "LO1/z;", "", "BoolType", "", "FloatArrayType", "", "FloatType", "", "IntArrayType", "", "IntType", "", "LongArrayType", "", "LongType", "ReferenceType", "", "StringArrayType", "StringType", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        public z<?> a(String type, String packageName) {
            String strSubstring;
            z<Integer> zVar = z.f3566d;
            if (t.a(zVar.b(), type)) {
                return zVar;
            }
            z zVar2 = z.f3568f;
            if (t.a(zVar2.b(), type)) {
                return zVar2;
            }
            z<Long> zVar3 = z.f3569g;
            if (t.a(zVar3.b(), type)) {
                return zVar3;
            }
            z zVar4 = z.f3570h;
            if (t.a(zVar4.b(), type)) {
                return zVar4;
            }
            z<Boolean> zVar5 = z.f3573k;
            if (t.a(zVar5.b(), type)) {
                return zVar5;
            }
            z zVar6 = z.f3574l;
            if (t.a(zVar6.b(), type)) {
                return zVar6;
            }
            z<String> zVar7 = z.f3575m;
            if (t.a(zVar7.b(), type)) {
                return zVar7;
            }
            z zVar8 = z.f3576n;
            if (t.a(zVar8.b(), type)) {
                return zVar8;
            }
            z<Float> zVar9 = z.f3571i;
            if (t.a(zVar9.b(), type)) {
                return zVar9;
            }
            z zVar10 = z.f3572j;
            if (t.a(zVar10.b(), type)) {
                return zVar10;
            }
            z<Integer> zVar11 = z.f3567e;
            if (t.a(zVar11.b(), type)) {
                return zVar11;
            }
            if (type == null || type.length() == 0) {
                return zVar7;
            }
            try {
                if (!s.N(type, ".", false, 2, (Object) null) || packageName == null) {
                    strSubstring = type;
                } else {
                    strSubstring = packageName + type;
                }
                if (s.y(type, "[]", false, 2, (Object) null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Class<?> cls = Class.forName(strSubstring);
                    if (Parcelable.class.isAssignableFrom(cls)) {
                        return new n(cls);
                    }
                    if (Serializable.class.isAssignableFrom(cls)) {
                        return new p(cls);
                    }
                } else {
                    Class<?> cls2 = Class.forName(strSubstring);
                    if (Parcelable.class.isAssignableFrom(cls2)) {
                        return new o(cls2);
                    }
                    if (Enum.class.isAssignableFrom(cls2)) {
                        return new m(cls2);
                    }
                    if (Serializable.class.isAssignableFrom(cls2)) {
                        return new q(cls2);
                    }
                }
                throw new IllegalArgumentException(strSubstring + " is not Serializable or Parcelable.");
            } catch (ClassNotFoundException e5) {
                throw new RuntimeException(e5);
            }
        }

        public final z<Object> b(String value) {
            t.f(value, "value");
            try {
                try {
                    try {
                        try {
                            z<Integer> zVar = z.f3566d;
                            zVar.h(value);
                            return zVar;
                        } catch (IllegalArgumentException unused) {
                            z<Float> zVar2 = z.f3571i;
                            zVar2.h(value);
                            return zVar2;
                        }
                    } catch (IllegalArgumentException unused2) {
                        z<Long> zVar3 = z.f3569g;
                        zVar3.h(value);
                        return zVar3;
                    }
                } catch (IllegalArgumentException unused3) {
                    return z.f3575m;
                }
            } catch (IllegalArgumentException unused4) {
                z<Boolean> zVar4 = z.f3573k;
                zVar4.h(value);
                return zVar4;
            }
        }

        public final z<Object> c(Object value) {
            if (value instanceof Integer) {
                return z.f3566d;
            }
            if (value instanceof int[]) {
                return z.f3568f;
            }
            if (value instanceof Long) {
                return z.f3569g;
            }
            if (value instanceof long[]) {
                return z.f3570h;
            }
            if (value instanceof Float) {
                return z.f3571i;
            }
            if (value instanceof float[]) {
                return z.f3572j;
            }
            if (value instanceof Boolean) {
                return z.f3573k;
            }
            if (value instanceof boolean[]) {
                return z.f3574l;
            }
            if ((value instanceof String) || value == null) {
                return z.f3575m;
            }
            if ((value instanceof Object[]) && (((Object[]) value) instanceof String[])) {
                return z.f3576n;
            }
            if (value.getClass().isArray()) {
                Class<?> componentType = value.getClass().getComponentType();
                t.c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = value.getClass().getComponentType();
                    if (componentType2 != null) {
                        return new n(componentType2);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                }
            }
            if (value.getClass().isArray()) {
                Class<?> componentType3 = value.getClass().getComponentType();
                t.c(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = value.getClass().getComponentType();
                    if (componentType4 != null) {
                        return new p(componentType4);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                }
            }
            if (value instanceof Parcelable) {
                return new o(value.getClass());
            }
            if (value instanceof Enum) {
                return new m(value.getClass());
            }
            if (value instanceof Serializable) {
                return new q(value.getClass());
            }
            throw new IllegalArgumentException("Object of type " + value.getClass().getName() + " is not supported for navigation arguments.");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\f\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00028\u00012\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LO1/z$m;", "", "D", "LO1/z$q;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "value", "j", "(Ljava/lang/String;)Ljava/lang/Enum;", "p", "Ljava/lang/Class;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class m<D extends Enum<?>> extends q<D> {

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private final Class<D> type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Class<D> cls) {
            super(false, cls);
            t.f(cls, "type");
            if (cls.isEnum()) {
                this.type = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
        }

        @Override // O1.z.q, kotlin.z
        public String b() {
            String name = this.type.getName();
            t.e(name, "type.name");
            return name;
        }

        @Override // O1.z.q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public D h(String value) {
            D d5;
            t.f(value, "value");
            D[] enumConstants = this.type.getEnumConstants();
            t.e(enumConstants, "type.enumConstants");
            int length = enumConstants.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    d5 = null;
                    break;
                }
                d5 = enumConstants[i5];
                if (s.z(d5.name(), value, true)) {
                    break;
                }
                i5++;
            }
            D d6 = d5;
            if (d6 != null) {
                return d6;
            }
            throw new IllegalArgumentException("Enum value " + value + " not found for type " + this.type.getName() + '.');
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"LO1/z$n;", "Landroid/os/Parcelable;", "D", "LO1/z;", "", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;[Landroid/os/Parcelable;)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Parcelable;", "h", "(Ljava/lang/String;)[Landroid/os/Parcelable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/Class;", "arrayType", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class n<D extends Parcelable> extends z<D[]> {

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final Class<D[]> arrayType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Class<D> cls) {
            super(true);
            t.f(cls, "type");
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
            }
            try {
                this.arrayType = (Class<D[]>) Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e5) {
                throw new RuntimeException(e5);
            }
        }

        @Override // kotlin.z
        public String b() {
            String name = this.arrayType.getName();
            t.e(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !t.a(n.class, other.getClass())) {
                return false;
            }
            return t.a(this.arrayType, ((n) other).arrayType);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public D[] a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (D[]) ((Parcelable[]) bundle.get(key));
        }

        @Override // kotlin.z
        public D[] h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        public int hashCode() {
            return this.arrayType.hashCode();
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, D[] value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            this.arrayType.cast(value);
            bundle.putParcelableArray(key, value);
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"LO1/z$o;", "D", "LO1/z;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "f", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "a", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "e", "(Ljava/lang/String;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/Class;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class o<D> extends z<D> {

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final Class<D> type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Class<D> cls) {
            super(true);
            t.f(cls, "type");
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.type = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
        }

        @Override // kotlin.z
        public D a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (D) bundle.get(key);
        }

        @Override // kotlin.z
        public String b() {
            String name = this.type.getName();
            t.e(name, "type.name");
            return name;
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: e */
        public D h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !t.a(o.class, other.getClass())) {
                return false;
            }
            return t.a(this.type, ((o) other).type);
        }

        @Override // kotlin.z
        public void f(Bundle bundle, String key, D value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            this.type.cast(value);
            if (value == null || (value instanceof Parcelable)) {
                bundle.putParcelable(key, (Parcelable) value);
            } else if (value instanceof Serializable) {
                bundle.putSerializable(key, (Serializable) value);
            }
        }

        public int hashCode() {
            return this.type.hashCode();
        }
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"LO1/z$p;", "Ljava/io/Serializable;", "D", "LO1/z;", "", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/io/Serializable;)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/io/Serializable;", "h", "(Ljava/lang/String;)[Ljava/io/Serializable;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/Class;", "arrayType", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class p<D extends Serializable> extends z<D[]> {

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final Class<D[]> arrayType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Class<D> cls) {
            super(true);
            t.f(cls, "type");
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            try {
                this.arrayType = (Class<D[]>) Class.forName("[L" + cls.getName() + ';');
            } catch (ClassNotFoundException e5) {
                throw new RuntimeException(e5);
            }
        }

        @Override // kotlin.z
        public String b() {
            String name = this.arrayType.getName();
            t.e(name, "arrayType.name");
            return name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || !t.a(p.class, other.getClass())) {
                return false;
            }
            return t.a(this.arrayType, ((p) other).arrayType);
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public D[] a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (D[]) ((Serializable[]) bundle.get(key));
        }

        @Override // kotlin.z
        public D[] h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        public int hashCode() {
            return this.arrayType.hashCode();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, D[] value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            this.arrayType.cast(value);
            bundle.putSerializable(key, value);
        }
    }

    public z(boolean z4) {
        this.isNullableAllowed = z4;
    }

    public abstract T a(Bundle bundle, String key);

    public abstract String b();

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsNullableAllowed() {
        return this.isNullableAllowed;
    }

    public final T d(Bundle bundle, String key, String value) {
        t.f(bundle, "bundle");
        t.f(key, "key");
        t.f(value, "value");
        T tH = h(value);
        f(bundle, key, tH);
        return tH;
    }

    /* JADX INFO: renamed from: e */
    public abstract T h(String value);

    public abstract void f(Bundle bundle, String key, T value);

    public String toString() {
        return b();
    }

    /* JADX INFO: compiled from: NavType.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001f\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"LO1/z$q;", "Ljava/io/Serializable;", "D", "LO1/z;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "", "nullableAllowed", "(ZLjava/lang/Class;)V", "Landroid/os/Bundle;", "bundle", "", "key", "value", "Lza/G;", "i", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V", "g", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "h", "(Ljava/lang/String;)Ljava/io/Serializable;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "o", "Ljava/lang/Class;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {1, p123z0.e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static class q<D extends Serializable> extends z<D> {

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private final Class<D> type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Class<D> cls) {
            super(true);
            t.f(cls, "type");
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
            }
            if (!cls.isEnum()) {
                this.type = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
        }

        @Override // kotlin.z
        public String b() {
            String name = this.type.getName();
            t.e(name, "type.name");
            return name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof q) {
                return t.a(this.type, ((q) other).type);
            }
            return false;
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public D a(Bundle bundle, String key) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            return (D) bundle.get(key);
        }

        @Override // kotlin.z
        public D h(String value) {
            t.f(value, "value");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        @Override // kotlin.z
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void f(Bundle bundle, String key, D value) {
            t.f(bundle, "bundle");
            t.f(key, "key");
            t.f(value, "value");
            this.type.cast(value);
            bundle.putSerializable(key, value);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z4, Class<D> cls) {
            super(z4);
            t.f(cls, "type");
            if (Serializable.class.isAssignableFrom(cls)) {
                this.type = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
    }
}
