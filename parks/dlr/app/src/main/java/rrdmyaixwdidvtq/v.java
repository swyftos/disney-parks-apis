package rrdmyaixwdidvtq;

import android.content.Context;
import android.os.Build;
import java.util.List;
import jq0.z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "", "", "requiredPermissions", "Ljava/util/List;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrantedPermissionsLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,70:1\n50#2,4:71\n*S KotlinDebug\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider\n*L\n56#1:71,4\n*E\n"})
public final class v extends jq0.d<JsonArray> {
    public static int j = 11;
    public static int k = 1;
    public static int l = 2;
    public static int m;

    @NotNull
    private final Context h;

    @NotNull
    private final List<String> i;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<JsonObjectBuilder, Unit> {

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.v$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nGrantedPermissionsLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider$provide$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1855#2,2:71\n*S KotlinDebug\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider$provide$2$1$1\n*L\n60#1:71,2\n*E\n"})
        public static final class C0019a extends Lambda implements Function1<JsonArrayBuilder, Unit> {
            public final /* synthetic */ v l;

            /* JADX INFO: renamed from: rrdmyaixwdidvtq.v$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class C0020a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
                public final /* synthetic */ String l;
                public final /* synthetic */ v p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0020a(String str, v vVar) {
                    super(1);
                    this.l = str;
                    this.p = vVar;
                }

                public static int f() {
                    return 2;
                }

                public static int g() {
                    return 30;
                }

                public static int h() {
                    return 1;
                }

                public static int i() {
                    return 0;
                }

                public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) throws Exception {
                    Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
                    int iG = g();
                    int iH = (iG * (h() + iG)) % f();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "permission", this.l);
                    boolean zE = z0.e(v.i(this.p), this.l);
                    int iG2 = g();
                    int iH2 = (iG2 * (h() + iG2)) % f();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "is_granted", Boolean.valueOf(zE));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Exception {
                    if (((g() + h()) * g()) % f() != i()) {
                        int iG = g();
                        int iH = (iG * (h() + iG)) % f();
                    }
                    a((JsonObjectBuilder) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0019a(v vVar) {
                super(1);
                this.l = vVar;
            }

            public static int f() {
                return 84;
            }

            public static int g() {
                return 1;
            }

            public static int h() {
                return 2;
            }

            public static int i() {
                return 0;
            }

            public final void a(@NotNull JsonArrayBuilder jsonArrayBuilder) {
                int iF = ((f() + g()) * f()) % h();
                i();
                Intrinsics.checkNotNullParameter(jsonArrayBuilder, "$this$putJsonArray");
                List<String> list = this.l.i;
                v vVar = this.l;
                for (String str : list) {
                    int iF2 = ((f() + g()) * f()) % h();
                    i();
                    JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new C0020a(str, vVar));
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                int iF = f();
                int iG = (iF * (g() + iF)) % h();
                a((JsonArrayBuilder) obj);
                Unit unit = Unit.INSTANCE;
                int iF2 = ((f() + g()) * f()) % h();
                i();
                return unit;
            }
        }

        public a() {
            super(1);
        }

        public static int f() {
            return 53;
        }

        public static int g() {
            return 1;
        }

        public static int h() {
            return 2;
        }

        public static int i() {
            return 0;
        }

        public final void a(@NotNull JsonObjectBuilder jsonObjectBuilder) {
            Intrinsics.checkNotNullParameter(jsonObjectBuilder, "$this$addJsonObject");
            Integer numValueOf = Integer.valueOf(Build.VERSION.SDK_INT);
            int iF = ((f() + g()) * f()) % h();
            i();
            JsonElementBuildersKt.put(jsonObjectBuilder, "os_api_level", numValueOf);
            C0019a c0019a = new C0019a(v.this);
            int iF2 = f();
            int iG = (iF2 * (g() + iF2)) % h();
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "permissions_list", c0019a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            JsonObjectBuilder jsonObjectBuilder = (JsonObjectBuilder) obj;
            if (((f() + g()) * f()) % h() != i()) {
                int iF = f();
                int iG = (iF * (g() + iF)) % h();
            }
            a(jsonObjectBuilder);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull Context context) {
        super(rrdmyaixwdidvtq.a.C0013a.a.k(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
        List<String> listMutableListOf = CollectionsKt.mutableListOf(new String[]{"android.permission.READ_PHONE_STATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.ACCESS_NETWORK_STATE", "android.permission.INTERNET", "android.permission.CHANGE_WIFI_STATE", "android.permission.GET_ACCOUNTS", "android.permission.GET_PACKAGE_SIZE", "android.permission.GET_TASKS", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", "android.permission.READ_CALENDAR", "android.permission.READ_CONTACTS", "android.permission.READ_SMS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_CALL_LOG", "android.permission.QUERY_ALL_PACKAGES", "com.google.android.providers.gsf.permission.READ_GSERVICES"});
        listMutableListOf.add("android.permission.USE_FINGERPRINT");
        this.i = listMutableListOf;
    }

    public static final /* synthetic */ Context i(v vVar) {
        int i = j;
        if ((i * (k + i)) % l != 0) {
            j = l();
            m = l();
        }
        int i2 = j;
        if ((i2 * (k + i2)) % k() != 0) {
            j = l();
            m = l();
        }
        return vVar.h;
    }

    public static int k() {
        return 2;
    }

    public static int l() {
        return 56;
    }

    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new a());
        int i = j;
        if ((i * (k + i)) % l != 0) {
            j = l();
            k = l();
        }
        return jsonArrayBuilder.build();
    }
}
