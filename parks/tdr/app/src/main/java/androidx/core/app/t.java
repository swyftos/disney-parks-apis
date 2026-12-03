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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t {

    /* JADX INFO: compiled from: ShareCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f8534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f8535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f8536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<String> f8537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<String> f8538e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ArrayList<String> f8539f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ArrayList<Uri> f8540g;

        public a(Context context) {
            Activity activity;
            this.f8534a = (Context) p062m0.h.g(context);
            Intent action = new Intent().setAction("android.intent.action.SEND");
            this.f8535b = action;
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
                this.f8535b.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                this.f8535b.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
            }
        }

        private void a(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.f8535b.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.f8535b.putExtra(str, strArr);
        }

        @Deprecated
        public static a c(Activity activity) {
            return new a(activity);
        }

        public Intent b() {
            return Intent.createChooser(d(), this.f8536c);
        }

        public Intent d() {
            ArrayList<String> arrayList = this.f8537d;
            if (arrayList != null) {
                a("android.intent.extra.EMAIL", arrayList);
                this.f8537d = null;
            }
            ArrayList<String> arrayList2 = this.f8538e;
            if (arrayList2 != null) {
                a("android.intent.extra.CC", arrayList2);
                this.f8538e = null;
            }
            ArrayList<String> arrayList3 = this.f8539f;
            if (arrayList3 != null) {
                a("android.intent.extra.BCC", arrayList3);
                this.f8539f = null;
            }
            ArrayList<Uri> arrayList4 = this.f8540g;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                this.f8535b.setAction("android.intent.action.SEND");
                ArrayList<Uri> arrayList5 = this.f8540g;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.f8535b.removeExtra("android.intent.extra.STREAM");
                    this.f8535b.setClipData(null);
                    Intent intent = this.f8535b;
                    intent.setFlags(intent.getFlags() & (-2));
                } else {
                    this.f8535b.putExtra("android.intent.extra.STREAM", this.f8540g.get(0));
                    t.a(this.f8535b, this.f8540g);
                }
            } else {
                this.f8535b.setAction("android.intent.action.SEND_MULTIPLE");
                this.f8535b.putParcelableArrayListExtra("android.intent.extra.STREAM", this.f8540g);
                t.a(this.f8535b, this.f8540g);
            }
            return this.f8535b;
        }

        public a e(CharSequence charSequence) {
            this.f8535b.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        public a f(String str) {
            this.f8535b.setType(str);
            return this;
        }
    }

    static void a(Intent intent, ArrayList<Uri> arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra("android.intent.extra.HTML_TEXT"), null, arrayList.get(0)));
        int size = arrayList.size();
        for (int i5 = 1; i5 < size; i5++) {
            clipData.addItem(new ClipData.Item(arrayList.get(i5)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }
}
