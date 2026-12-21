package androidx.core.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShareCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t {

    /* JADX INFO: compiled from: ShareCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f17886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f17887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f17888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<String> f17889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<String> f17890e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ArrayList<String> f17891f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ArrayList<Uri> f17892g;

        public a(Context context) {
            Activity activity;
            this.f17886a = (Context) p146l0.h.g(context);
            Intent action = new Intent().setAction("android.intent.action.SEND");
            this.f17887b = action;
            action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
            action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
            action.addFlags(524288);
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity != null) {
                ComponentName componentName = activity.getComponentName();
                this.f17887b.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                this.f17887b.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
            }
        }

        private void a(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.f17887b.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.f17887b.putExtra(str, strArr);
        }

        @Deprecated
        public static a c(Activity activity) {
            return new a(activity);
        }

        public Intent b() {
            return Intent.createChooser(d(), this.f17888c);
        }

        public Intent d() {
            ArrayList<String> arrayList = this.f17889d;
            if (arrayList != null) {
                a("android.intent.extra.EMAIL", arrayList);
                this.f17889d = null;
            }
            ArrayList<String> arrayList2 = this.f17890e;
            if (arrayList2 != null) {
                a("android.intent.extra.CC", arrayList2);
                this.f17890e = null;
            }
            ArrayList<String> arrayList3 = this.f17891f;
            if (arrayList3 != null) {
                a("android.intent.extra.BCC", arrayList3);
                this.f17891f = null;
            }
            ArrayList<Uri> arrayList4 = this.f17892g;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                this.f17887b.setAction("android.intent.action.SEND");
                ArrayList<Uri> arrayList5 = this.f17892g;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.f17887b.removeExtra("android.intent.extra.STREAM");
                    this.f17887b.setClipData(null);
                    Intent intent = this.f17887b;
                    intent.setFlags(intent.getFlags() & (-2));
                } else {
                    this.f17887b.putExtra("android.intent.extra.STREAM", this.f17892g.get(0));
                    t.a(this.f17887b, this.f17892g);
                }
            } else {
                this.f17887b.setAction("android.intent.action.SEND_MULTIPLE");
                this.f17887b.putParcelableArrayListExtra("android.intent.extra.STREAM", this.f17892g);
                t.a(this.f17887b, this.f17892g);
            }
            return this.f17887b;
        }

        public a e(CharSequence charSequence) {
            this.f17887b.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        public a f(String str) {
            this.f17887b.setType(str);
            return this;
        }
    }

    static void a(Intent intent, ArrayList<Uri> arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra("android.intent.extra.HTML_TEXT"), null, arrayList.get(0)));
        int size = arrayList.size();
        for (int i10 = 1; i10 < size; i10++) {
            clipData.addItem(new ClipData.Item(arrayList.get(i10)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }
}
