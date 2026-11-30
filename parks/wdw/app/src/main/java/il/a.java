package il;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.n;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lil/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lcom/disney/wdpro/analytics/n;", "analyticsSecretConfig", "<init>", "(Lcom/disney/wdpro/analytics/n;)V", "Landroid/content/Context;", "context", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Landroid/content/Context;)Z", "Landroid/content/SharedPreferences;", "a", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/content/Context;)V", "c", "()Z", "e", "isEdgeEnabled", "f", "(ZLandroid/content/Context;)V", "Lcom/disney/wdpro/analytics/n;", ResidentOffersDataFactory.EMPTY_STRING, "KEY_PREFERENCE_EDGE", "Ljava/lang/String;", "KEY_EDGE_ENABLE", "isEdgeEnableFromCouchbase", "Z", "analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @Nullable
    private final n analyticsSecretConfig;
    private boolean isEdgeEnableFromCouchbase;

    @NotNull
    private final String KEY_PREFERENCE_EDGE = "edgePreference";

    @NotNull
    private final String KEY_EDGE_ENABLE = "isEnableEdge";

    /* JADX INFO: renamed from: il.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0234a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[n.a.values().length];
            try {
                iArr[n.a.COUCHBASE_TOGGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.a.FORCE_ADOBE_ANALYTICS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n.a.FORCE_EDGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n.a.FORCE_BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public a(@Nullable n nVar) {
        this.analyticsSecretConfig = nVar;
    }

    private final SharedPreferences a(Context context) {
        if (context != null) {
            return context.getSharedPreferences(this.KEY_PREFERENCE_EDGE, 0);
        }
        return null;
    }

    private final boolean d(Context context) {
        SharedPreferences sharedPreferencesA = a(context);
        if (sharedPreferencesA != null) {
            return sharedPreferencesA.getBoolean(this.KEY_EDGE_ENABLE, false);
        }
        return false;
    }

    public final void b(@Nullable Context context) {
        this.isEdgeEnableFromCouchbase = d(context);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean c() throws NoWhenBranchMatchedException {
        n nVar = this.analyticsSecretConfig;
        n.a aVarE = nVar != null ? nVar.e() : null;
        int i = aVarE == null ? -1 : C0234a.$EnumSwitchMapping$0[aVarE.ordinal()];
        if (i == -1 || i == 1) {
            return !this.isEdgeEnableFromCouchbase;
        }
        if (i == 2) {
            return true;
        }
        if (i == 3) {
            return false;
        }
        if (i == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean e() throws NoWhenBranchMatchedException {
        n nVar = this.analyticsSecretConfig;
        n.a aVarE = nVar != null ? nVar.e() : null;
        int i = aVarE == null ? -1 : C0234a.$EnumSwitchMapping$0[aVarE.ordinal()];
        if (i == -1 || i == 1) {
            return this.isEdgeEnableFromCouchbase;
        }
        if (i == 2) {
            return false;
        }
        if (i == 3 || i == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void f(boolean isEdgeEnabled, @Nullable Context context) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        this.isEdgeEnableFromCouchbase = isEdgeEnabled;
        SharedPreferences sharedPreferencesA = a(context);
        if (sharedPreferencesA == null || (editorEdit = sharedPreferencesA.edit()) == null || (editorPutBoolean = editorEdit.putBoolean(this.KEY_EDGE_ENABLE, isEdgeEnabled)) == null) {
            return;
        }
        editorPutBoolean.apply();
    }
}
