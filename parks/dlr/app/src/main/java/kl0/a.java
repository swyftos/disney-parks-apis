package kl0;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.venuenext.vncoredata.utils.Utils;
import hl0.j;
import hl0.t;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class a {
    private static WeakReference<Activity> a;

    /* JADX INFO: renamed from: kl0.a$a, reason: collision with other inner class name */
    class RunnableC0035a implements Runnable {
        final /* synthetic */ JSONObject a;

        RunnableC0035a(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.f(a.e(this.a, Utils.Str.EMPTY_STRING));
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    class c implements DialogInterface.OnClickListener {
        final /* synthetic */ JSONObject a;

        c(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            a.f(a.e(this.a, "r"));
        }
    }

    class d implements DialogInterface.OnClickListener {
        final /* synthetic */ JSONObject a;

        d(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            a.f(a.e(this.a, "g"));
        }
    }

    class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    private static void c() {
        if (a.get() != null) {
            new AlertDialog.Builder(a.get(), R.style.Theme.Material.Dialog.Alert).setTitle("Branch Deeplink Routing Support").setMessage("Bummer. It seems like +clicked_branch_link is false - we didn't deep link.  Double check that the link you're clicking has the same branch_key that is being used in your Manifest file. Return to Chrome when you're ready to test again.").setNeutralButton("Got it", new e()).setCancelable(false).setIcon(R.drawable.sym_def_app_icon).show();
        }
    }

    private static String d() {
        if (hl0.c.P() == null || hl0.c.P().Q() == null) {
            return Utils.Str.EMPTY_STRING;
        }
        return hl0.c.P().Q().optString("~" + t.ReferringLink.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(JSONObject jSONObject, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = Utils.Str.EMPTY_STRING;
        try {
            str7 = jSONObject.getString("~" + t.ReferringLink.getKey()).split("\\?")[0];
        } catch (Exception unused) {
            j.l("Failed to get referring link");
        }
        String string = str7 + "?validate=true";
        if (!TextUtils.isEmpty(str)) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                if (jSONObject.getString("ct").equals("t1")) {
                    str2 = "&t1=" + str;
                } else {
                    str2 = "&t1=" + jSONObject.getString("t1");
                }
                sb.append(str2);
                String string2 = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string2);
                if (jSONObject.getString("ct").equals("t2")) {
                    str3 = "&t2=" + str;
                } else {
                    str3 = "&t2=" + jSONObject.getString("t2");
                }
                sb2.append(str3);
                String string3 = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string3);
                if (jSONObject.getString("ct").equals("t3")) {
                    str4 = "&t3=" + str;
                } else {
                    str4 = "&t3=" + jSONObject.getString("t3");
                }
                sb3.append(str4);
                String string4 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string4);
                if (jSONObject.getString("ct").equals("t4")) {
                    str5 = "&t4=" + str;
                } else {
                    str5 = "&t4=" + jSONObject.getString("t4");
                }
                sb4.append(str5);
                String string5 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string5);
                if (jSONObject.getString("ct").equals("t5")) {
                    str6 = "&t5=" + str;
                } else {
                    str6 = "&t5=" + jSONObject.getString("t5");
                }
                sb5.append(str6);
                string = sb5.toString();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return string + "&os=android";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(String str) {
        if (a.get() != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str).buildUpon().appendQueryParameter("$uri_redirect_mode", "2").build());
            intent.addFlags(268435456);
            intent.setPackage("com.android.chrome");
            a.get().getPackageManager().queryIntentActivities(intent, 0);
            try {
                a.get().startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                intent.setPackage(null);
                a.get().startActivity(intent);
            }
        }
    }

    public static void g(WeakReference<Activity> weakReference) {
        a = weakReference;
        if (TextUtils.isEmpty(d()) || weakReference == null) {
            return;
        }
        JSONObject jSONObjectQ = hl0.c.P().Q();
        if (jSONObjectQ.optInt("_branch_validate") != 60514) {
            if (jSONObjectQ.optBoolean("bnc_validate")) {
                new Handler().postDelayed(new RunnableC0035a(jSONObjectQ), 500L);
            }
        } else if (jSONObjectQ.optBoolean(t.Clicked_Branch_Link.getKey())) {
            h(jSONObjectQ);
        } else {
            c();
        }
    }

    private static void h(JSONObject jSONObject) {
        if (a.get() != null) {
            new AlertDialog.Builder(a.get(), R.style.Theme.Material.Dialog.Alert).setTitle("Branch Deeplinking Routing").setMessage("Good news - we got link data. Now a question for you, astute developer: did the app deep link to the specific piece of content you expected to see?").setPositiveButton("Yes", new d(jSONObject)).setNegativeButton("No", new c(jSONObject)).setNeutralButton(R.string.cancel, new b()).setCancelable(false).setIcon(R.drawable.sym_def_app_icon).show();
        }
    }
}
