package rrdmyaixwdidvtq;

import android.content.Context;
import android.os.Build;
import gq0.z0;
import java.util.List;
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

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "", "", "requiredPermissions", "Ljava/util/List;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrantedPermissionsLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,70:1\n50#2,4:71\n*S KotlinDebug\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider\n*L\n56#1:71,4\n*E\n"})
public final class v extends gq0.d<JsonArray> {
    public static int j = 11;
    public static int k = 1;
    public static int l = 2;
    public static int m;
    private final Context h;
    private final List<String> i;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<JsonObjectBuilder, Unit> {

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.v$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonArrayBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nGrantedPermissionsLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider$provide$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1855#2,2:71\n*S KotlinDebug\n*F\n+ 1 GrantedPermissionsLogsProvider.kt\ncom/inmobile/sse/datacollection/core/GrantedPermissionsLogsProvider$provide$2$1$1\n*L\n60#1:71,2\n*E\n"})
        public static final class C0106a extends Lambda implements Function1<JsonArrayBuilder, Unit> {
            public final /* synthetic */ v a;

            /* JADX INFO: renamed from: rrdmyaixwdidvtq.v$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class C0107a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
                public final /* synthetic */ String a;
                public final /* synthetic */ v b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0107a(String str, v vVar) {
                    super(1);
                    this.a = str;
                    this.b = vVar;
                }

                public static int b() {
                    return 2;
                }

                public static int c() {
                    return 30;
                }

                public static int d() {
                    return 1;
                }

                public static int e() {
                    return 0;
                }

                public final void a(JsonObjectBuilder addJsonObject) throws Exception {
                    Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
                    int iC = c();
                    int iD = (iC * (d() + iC)) % b();
                    JsonElementBuildersKt.put(addJsonObject, "permission", this.a);
                    boolean zE = z0.e(v.i(this.b), this.a);
                    int iC2 = c();
                    int iD2 = (iC2 * (d() + iC2)) % b();
                    JsonElementBuildersKt.put(addJsonObject, "is_granted", Boolean.valueOf(zE));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JsonObjectBuilder jsonObjectBuilder) throws Exception {
                    if (((c() + d()) * c()) % b() != e()) {
                        int iC = c();
                        int iD = (iC * (d() + iC)) % b();
                    }
                    a(jsonObjectBuilder);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0106a(v vVar) {
                super(1);
                this.a = vVar;
            }

            public static int b() {
                return 84;
            }

            public static int c() {
                return 1;
            }

            public static int d() {
                return 2;
            }

            public static int e() {
                return 0;
            }

            public final void a(JsonArrayBuilder putJsonArray) {
                int iB = ((b() + c()) * b()) % d();
                e();
                Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
                List<String> list = this.a.i;
                v vVar = this.a;
                for (String str : list) {
                    int iB2 = ((b() + c()) * b()) % d();
                    e();
                    JsonElementBuildersKt.addJsonObject(putJsonArray, new C0107a(str, vVar));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonArrayBuilder jsonArrayBuilder) {
                int iB = b();
                int iC = (iB * (c() + iB)) % d();
                a(jsonArrayBuilder);
                Unit unit = Unit.INSTANCE;
                int iB2 = ((b() + c()) * b()) % d();
                e();
                return unit;
            }
        }

        public a() {
            super(1);
        }

        public static int b() {
            return 53;
        }

        public static int c() {
            return 1;
        }

        public static int d() {
            return 2;
        }

        public static int e() {
            return 0;
        }

        public final void a(JsonObjectBuilder addJsonObject) {
            Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
            Integer numValueOf = Integer.valueOf(Build.VERSION.SDK_INT);
            int iB = ((b() + c()) * b()) % d();
            e();
            JsonElementBuildersKt.put(addJsonObject, "os_api_level", numValueOf);
            C0106a c0106a = new C0106a(v.this);
            int iB2 = b();
            int iC = (iB2 * (c() + iB2)) % d();
            JsonElementBuildersKt.putJsonArray(addJsonObject, "permissions_list", c0106a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonObjectBuilder jsonObjectBuilder) {
            JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder;
            if (((b() + c()) * b()) % d() != e()) {
                int iB = b();
                int iC = (iB * (c() + iB)) % d();
            }
            a(jsonObjectBuilder2);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context appContext) {
        super(rrdmyaixwdidvtq.a.C0100a.a.k(), null, 2, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.h = appContext;
        List<String> listMutableListOf = CollectionsKt.mutableListOf("android.permission.READ_PHONE_STATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.ACCESS_NETWORK_STATE", "android.permission.INTERNET", "android.permission.CHANGE_WIFI_STATE", "android.permission.GET_ACCOUNTS", "android.permission.GET_PACKAGE_SIZE", "android.permission.GET_TASKS", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", "android.permission.READ_CALENDAR", "android.permission.READ_CONTACTS", "android.permission.READ_SMS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_CALL_LOG", "android.permission.QUERY_ALL_PACKAGES", "com.google.android.providers.gsf.permission.READ_GSERVICES");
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

    @Override // gq0.d
    public Object f(Continuation<? super JsonArray> continuation) {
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
