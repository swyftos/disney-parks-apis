package kotlin;

import Ka.l;
import Pa.f;
import Ta.m;
import Ua.s;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.app.b;
import androidx.core.content.a;
import androidx.navigation.R$styleable;
import com.disney.id.android.Guest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: renamed from: N1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityNavigator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@C.b("activity")
@p144kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001f \u0016B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"LN1/b;", "LN1/C;", "LN1/b$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "l", "()LN1/b$b;", "", "k", "()Z", "destination", "Landroid/os/Bundle;", "args", "LN1/w;", "navOptions", "LN1/C$a;", "navigatorExtras", "LN1/r;", "m", "(LN1/b$b;Landroid/os/Bundle;LN1/w;LN1/C$a;)LN1/r;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "hostActivity", "e", "a", "b", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class C1654b extends C<C0089b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Activity hostActivity;

    /* JADX INFO: renamed from: N1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityNavigator.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\tJ\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\tJ\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R(\u0010/\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R(\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010!R(\u00103\u001a\u0004\u0018\u00010\u00132\b\u0010*\u001a\u0004\u0018\u00010\u00138F@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R(\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010*\u001a\u0004\u0018\u00010\u00068F@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b7\u0010!¨\u00068"}, d2 = {"LN1/b$b;", "LN1/r;", "LN1/C;", "activityNavigator", "<init>", "(LN1/C;)V", "", "dataPattern", "S", "(Ljava/lang/String;)LN1/b$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lza/G;", "y", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "packageName", "T", "Landroid/content/ComponentName;", "name", "Q", "(Landroid/content/ComponentName;)LN1/b$b;", "action", "P", "Landroid/net/Uri;", Guest.DATA, "R", "(Landroid/net/Uri;)LN1/b$b;", "", "I", "()Z", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Intent;", "<set-?>", "l", "Landroid/content/Intent;", "O", "()Landroid/content/Intent;", "intent", "m", "Ljava/lang/String;", "M", "component", "Landroid/content/ComponentName;", "K", "()Landroid/content/ComponentName;", "J", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static class C0089b extends r {

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private Intent intent;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private String dataPattern;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0089b(C<? extends C0089b> activityNavigator) {
            super(activityNavigator);
            C4448t.f(activityNavigator, "activityNavigator");
        }

        @Override // kotlin.r
        public boolean I() {
            return false;
        }

        public final String J() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        public final ComponentName K() {
            Intent intent = this.intent;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        /* JADX INFO: renamed from: M, reason: from getter */
        public final String getDataPattern() {
            return this.dataPattern;
        }

        /* JADX INFO: renamed from: O, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        public final C0089b P(String action) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            C4448t.c(intent);
            intent.setAction(action);
            return this;
        }

        public final C0089b Q(ComponentName name) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            C4448t.c(intent);
            intent.setComponent(name);
            return this;
        }

        public final C0089b R(Uri data) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            C4448t.c(intent);
            intent.setData(data);
            return this;
        }

        public final C0089b S(String dataPattern) {
            this.dataPattern = dataPattern;
            return this;
        }

        public final C0089b T(String packageName) {
            if (this.intent == null) {
                this.intent = new Intent();
            }
            Intent intent = this.intent;
            C4448t.c(intent);
            intent.setPackage(packageName);
            return this;
        }

        @Override // kotlin.r
        public boolean equals(Object other) {
            boolean zFilterEquals;
            if (other != null && (other instanceof C0089b) && super.equals(other)) {
                Intent intent = this.intent;
                if (intent != null) {
                    zFilterEquals = intent.filterEquals(((C0089b) other).intent);
                } else {
                    zFilterEquals = ((C0089b) other).intent == null;
                }
                if (zFilterEquals && C4448t.a(this.dataPattern, ((C0089b) other).dataPattern)) {
                    return true;
                }
            }
            return false;
        }

        @Override // kotlin.r
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.intent;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.dataPattern;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // kotlin.r
        public String toString() {
            ComponentName componentNameK = K();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (componentNameK != null) {
                sb2.append(" class=");
                sb2.append(componentNameK.getClassName());
            } else {
                String strJ = J();
                if (strJ != null) {
                    sb2.append(" action=");
                    sb2.append(strJ);
                }
            }
            String string = sb2.toString();
            C4448t.e(string, "sb.toString()");
            return string;
        }

        @Override // kotlin.r
        public void y(Context context, AttributeSet attrs) {
            C4448t.f(context, "context");
            C4448t.f(attrs, "attrs");
            super.y(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R$styleable.ActivityNavigator);
            C4448t.e(typedArrayObtainAttributes, "context.resources.obtain…tyNavigator\n            )");
            String string = typedArrayObtainAttributes.getString(R$styleable.ActivityNavigator_targetPackage);
            if (string != null) {
                String packageName = context.getPackageName();
                C4448t.e(packageName, "context.packageName");
                string = s.H(string, "${applicationId}", packageName, false, 4, null);
            }
            T(string);
            String string2 = typedArrayObtainAttributes.getString(R$styleable.ActivityNavigator_android_name);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                Q(new ComponentName(context, string2));
            }
            P(typedArrayObtainAttributes.getString(R$styleable.ActivityNavigator_action));
            String string3 = typedArrayObtainAttributes.getString(R$styleable.ActivityNavigator_data);
            if (string3 != null) {
                R(Uri.parse(string3));
            }
            S(typedArrayObtainAttributes.getString(R$styleable.ActivityNavigator_dataPattern));
            typedArrayObtainAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: N1.b$c */
    /* JADX INFO: compiled from: ActivityNavigator.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"LN1/b$c;", "LN1/C$a;", "", "a", "I", "b", "()I", "flags", "Landroidx/core/app/b;", "Landroidx/core/app/b;", "()Landroidx/core/app/b;", "activityOptions", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class c implements C.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int flags;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final b activityOptions;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getActivityOptions() {
            return this.activityOptions;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFlags() {
            return this.flags;
        }
    }

    /* JADX INFO: renamed from: N1.b$d */
    /* JADX INFO: compiled from: ActivityNavigator.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/content/Context;", "it", "a", "(Landroid/content/Context;)Landroid/content/Context;"}, k = 3, mv = {1, e.STRING_SET_FIELD_NUMBER, 0})
    static final class d extends AbstractC4450v implements l<Context, Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f8999a = new d();

        d() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context invoke(Context it) {
            C4448t.f(it, "it");
            if (it instanceof ContextWrapper) {
                return ((ContextWrapper) it).getBaseContext();
            }
            return null;
        }
    }

    public C1654b(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        for (Object obj : m.p(context, d.f8999a)) {
            if (((Context) obj) instanceof Activity) {
                this.hostActivity = (Activity) obj;
            }
        }
        obj = null;
        this.hostActivity = (Activity) obj;
    }

    @Override // kotlin.C
    public boolean k() {
        Activity activity = this.hostActivity;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // kotlin.C
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C0089b a() {
        return new C0089b(this);
    }

    @Override // kotlin.C
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public r d(C0089b destination, Bundle args, w navOptions, C.a navigatorExtras) {
        b activityOptions;
        Intent intent;
        int intExtra;
        C4448t.f(destination, "destination");
        if (destination.getIntent() == null) {
            throw new IllegalStateException(("Destination " + destination.getId() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.getIntent());
        if (args != null) {
            intent2.putExtras(args);
            String dataPattern = destination.getDataPattern();
            if (dataPattern != null && dataPattern.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(dataPattern);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (!args.containsKey(strGroup)) {
                        throw new IllegalArgumentException("Could not find " + strGroup + " in " + args + " to fill data pattern " + dataPattern);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(String.valueOf(args.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z10 = navigatorExtras instanceof c;
        if (z10) {
            intent2.addFlags(((c) navigatorExtras).getFlags());
        }
        if (this.hostActivity == null) {
            intent2.addFlags(268435456);
        }
        if (navOptions != null && navOptions.getSingleTop()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.hostActivity;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.getId());
        Resources resources = this.context.getResources();
        if (navOptions != null) {
            int popEnterAnim = navOptions.getPopEnterAnim();
            int popExitAnim = navOptions.getPopExitAnim();
            if ((popEnterAnim <= 0 || !C4448t.a(resources.getResourceTypeName(popEnterAnim), "animator")) && (popExitAnim <= 0 || !C4448t.a(resources.getResourceTypeName(popExitAnim), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", popEnterAnim);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", popExitAnim);
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(popEnterAnim) + " and popExit resource " + resources.getResourceName(popExitAnim) + " when launching " + destination);
            }
        }
        if (!z10 || (activityOptions = ((c) navigatorExtras).getActivityOptions()) == null) {
            this.context.startActivity(intent2);
        } else {
            a.i(this.context, intent2, activityOptions.b());
        }
        if (navOptions == null || this.hostActivity == null) {
            return null;
        }
        int enterAnim = navOptions.getEnterAnim();
        int exitAnim = navOptions.getExitAnim();
        if ((enterAnim <= 0 || !C4448t.a(resources.getResourceTypeName(enterAnim), "animator")) && (exitAnim <= 0 || !C4448t.a(resources.getResourceTypeName(exitAnim), "animator"))) {
            if (enterAnim < 0 && exitAnim < 0) {
                return null;
            }
            this.hostActivity.overridePendingTransition(f.c(enterAnim, 0), f.c(exitAnim, 0));
            return null;
        }
        Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(enterAnim) + " and exit resource " + resources.getResourceName(exitAnim) + "when launching " + destination);
        return null;
    }
}
