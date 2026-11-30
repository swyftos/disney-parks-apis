package com.disney.wdpro.mstemplate.engine.util;

import androidx.core.app.NotificationCompat;
import com.disney.wdpro.mstemplate.engine.observer.ConvertFileObserver;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager;", "", "convertFile", "", "convertParam", "Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;", "cancelConvert", "registerConvertFileObserver", "observer", "Lcom/disney/wdpro/mstemplate/engine/observer/ConvertFileObserver;", "unregisterConvertFileObserver", "ConvertParam", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IConvertManager {

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u001a\u0010\b\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006JB\u0010\b\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011H\u0002R\u001e\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam;", "", "<init>", "()V", "paramMap", "", "", "Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam$Param;", "appendParam", "", "param", "srcPath", "dstPath", "fromPosition", "", "toPosition", "configurations", "Ljava/util/Hashtable;", "Param", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ConvertParam {
        public Map<String, Param> paramMap = new HashMap();

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00168FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/util/IConvertManager$ConvertParam$Param;", "", "<init>", "()V", "taskId", "", NotificationCompat.CATEGORY_PROGRESS, "", "isFinish", "", "()Z", "setFinish", "(Z)V", "isSuccess", "setSuccess", "isReconvertExecute", "srcFile", "", "dstFile", "fromPosition", "toPosition", "configurations", "Ljava/util/Hashtable;", "getConfigurations", "()Ljava/util/Hashtable;", "setConfigurations", "(Ljava/util/Hashtable;)V", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Param {
            private Hashtable<String, Object> configurations;
            public String dstFile;
            public long fromPosition;
            private boolean isFinish;
            public boolean isReconvertExecute;
            private boolean isSuccess;
            public int progress;
            public String srcFile;
            public long taskId;
            public long toPosition = -1;

            public final Hashtable<String, Object> getConfigurations() {
                Hashtable<String, Object> hashtable = this.configurations;
                if (hashtable != null) {
                    return hashtable;
                }
                Hashtable<String, Object> hashtable2 = new Hashtable<>();
                this.configurations = hashtable2;
                return hashtable2;
            }

            /* JADX INFO: renamed from: isFinish, reason: from getter */
            public final boolean getIsFinish() {
                return this.isFinish;
            }

            /* JADX INFO: renamed from: isSuccess, reason: from getter */
            public final boolean getIsSuccess() {
                return this.isSuccess;
            }

            public final void setConfigurations(Hashtable<String, Object> hashtable) {
                this.configurations = hashtable;
            }

            public final void setFinish(boolean z) {
                this.isFinish = z;
            }

            public final void setSuccess(boolean z) {
                this.isSuccess = z;
            }
        }

        private final void appendParam(String srcPath, String dstPath, long fromPosition, long toPosition, Hashtable<String, Object> configurations) {
            Param param = new Param();
            param.srcFile = srcPath;
            param.dstFile = dstPath;
            param.fromPosition = fromPosition;
            param.toPosition = toPosition;
            param.setConfigurations(configurations);
            if (srcPath != null) {
                this.paramMap.put(srcPath, param);
            }
        }

        public final void appendParam(Param param) {
            String str;
            if (param == null || (str = param.srcFile) == null) {
                return;
            }
            this.paramMap.put(str, param);
        }

        public final void appendParam(String srcPath, String dstPath) {
            appendParam(srcPath, dstPath, -1L, -1L, null);
        }
    }

    void cancelConvert();

    void convertFile(ConvertParam convertParam);

    void registerConvertFileObserver(ConvertFileObserver observer);

    void unregisterConvertFileObserver(ConvertFileObserver observer);
}
