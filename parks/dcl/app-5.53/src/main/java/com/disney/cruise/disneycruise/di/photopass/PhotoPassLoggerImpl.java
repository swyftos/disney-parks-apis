package com.disney.cruise.disneycruise.di.photopass;

import android.content.Context;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.photopassdownloads.utils.LogLevel;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclPhotoPassDownloadsModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/di/photopass/PhotoPassLoggerImpl;", "Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", InAppMessageBase.MESSAGE, "Lcom/disney/wdpro/photopassdownloads/utils/LogLevel;", "level", "", "log", "(Ljava/lang/String;Lcom/disney/wdpro/photopassdownloads/utils/LogLevel;)V", "Landroid/content/Context;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PhotoPassLoggerImpl implements Logger {
    private final Context context;

    /* JADX INFO: compiled from: DclPhotoPassDownloadsModule.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PhotoPassLoggerImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public void log(String message, LogLevel level) {
        Intrinsics.checkNotNullParameter(message, InAppMessageBase.MESSAGE);
        Intrinsics.checkNotNullParameter(level, "level");
        int i = WhenMappings.$EnumSwitchMapping$0[level.ordinal()];
        if (i == 1) {
            DLog.d(message, new Object[0]);
            return;
        }
        if (i == 2) {
            DLog.i(message, new Object[0]);
        } else if (i == 3) {
            DLog.w(message, new Object[0]);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            DLog.e(message, new Object[0]);
        }
    }
}
