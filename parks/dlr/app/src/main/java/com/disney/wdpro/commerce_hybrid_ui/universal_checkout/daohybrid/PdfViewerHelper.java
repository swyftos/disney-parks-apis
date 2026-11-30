package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.daohybrid;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.b;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000j\u0002\b\u0004¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/PdfViewerHelper;", "", "<init>", "(Ljava/lang/String;I)V", "INSTANCE", "pdfFileName", "", "writeBytesAsFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "bytes", "", "viewPdfFile", "", "file", "activity", "Landroid/app/Activity;", "authority", "getPdfAgreementsDir", "deletePdfAgreementsDir", "", "dir", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public enum PdfViewerHelper {
    INSTANCE;


    @NotNull
    private static final String APPLICATION_CONTENT_TYPE_PDF = "application/pdf";

    @NotNull
    private static final String DIR_NAME = "pdf_agreements";

    @NotNull
    private static final String TAG = "PdfHelper";

    @NotNull
    private final String pdfFileName = "agreement.pdf";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/PdfViewerHelper$Companion;", "", "<init>", "()V", "DIR_NAME", "", "APPLICATION_CONTENT_TYPE_PDF", "TAG", "instance", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/PdfViewerHelper;", "getInstance", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/daohybrid/PdfViewerHelper;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PdfViewerHelper getInstance() {
            return PdfViewerHelper.INSTANCE;
        }

        private Companion() {
        }
    }

    PdfViewerHelper() {
    }

    @NotNull
    public static EnumEntries<PdfViewerHelper> getEntries() {
        return $ENTRIES;
    }

    public final boolean deletePdfAgreementsDir(@Nullable File dir) {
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

    @NotNull
    public final File getPdfAgreementsDir(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getCacheDir(), DIR_NAME);
    }

    public final void viewPdfFile(@NotNull File file, @NotNull Activity activity, @NotNull String authority) throws Exception {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(authority, "authority");
        try {
            Uri uriForFile = b.getUriForFile(activity, authority, file);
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

    @NotNull
    public final File writeBytesAsFile(@NotNull Context context, @Nullable byte[] bytes) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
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
