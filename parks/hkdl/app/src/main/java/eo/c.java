package eo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Leo/c;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "bytes", "Ljava/io/File;", "writeBytesAsFile", "(Landroid/content/Context;[B)Ljava/io/File;", "file", "Landroid/app/Activity;", "activity", "", "authority", "", "viewPdfFile", "(Ljava/io/File;Landroid/app/Activity;Ljava/lang/String;)V", "getPdfAgreementsDir", "(Landroid/content/Context;)Ljava/io/File;", "dir", "", "deletePdfAgreementsDir", "(Ljava/io/File;)Z", "pdfFileName", "Ljava/lang/String;", "Companion", "a", "INSTANCE", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public enum c {
    INSTANCE;

    private static final String APPLICATION_CONTENT_TYPE_PDF = "application/pdf";
    private static final String DIR_NAME = "pdf_agreements";
    private static final String TAG = "PdfHelper";
    private final String pdfFileName = "agreement.pdf";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    c() {
    }

    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    public final boolean deletePdfAgreementsDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] list = dir.list();
            Intrinsics.checkNotNull(list);
            for (String str : list) {
                if (!deletePdfAgreementsDir(new File(dir, str))) {
                    return false;
                }
            }
        }
        return dir != null && dir.delete();
    }

    public final File getPdfAgreementsDir(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new File(context.getCacheDir(), DIR_NAME);
    }

    public final void viewPdfFile(File file, Activity activity, String authority) throws Exception {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(authority, "authority");
        try {
            Uri uriForFile = androidx.core.content.b.getUriForFile(activity, authority, file);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile, APPLICATION_CONTENT_TYPE_PDF);
            intent.setFlags(67108864);
            intent.addFlags(1);
            activity.startActivity(intent);
        } catch (Exception e) {
            String message = e.getMessage();
            Intrinsics.checkNotNull(message);
            LogInstrumentation.e(TAG, message);
            throw new Exception(e.getMessage());
        }
    }

    public final File writeBytesAsFile(Context context, byte[] bytes) throws Exception {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        if (bytes == null) {
            throw new Exception("No pdf data is available");
        }
        File pdfAgreementsDir = getPdfAgreementsDir(context);
        try {
            pdfAgreementsDir.mkdirs();
            try {
                File file = new File(pdfAgreementsDir, this.pdfFileName);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(bytes);
                fileOutputStream.close();
                return file;
            } catch (IOException e) {
                String message = e.getMessage();
                Intrinsics.checkNotNull(message);
                LogInstrumentation.e(TAG, message);
                throw new Exception("Error writing pdf data bytes to cache");
            }
        } catch (SecurityException e2) {
            String message2 = e2.getMessage();
            Intrinsics.checkNotNull(message2);
            LogInstrumentation.e(TAG, message2);
            throw new Exception("Permissions issue");
        }
    }
}
