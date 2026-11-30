package com.disney.wdpro.mstemplate.engine.util;

import android.os.Handler;
import android.text.TextUtils;
import com.disney.wdpro.mstemplate.engine.observer.ConvertFileObservable;
import com.disney.wdpro.mstemplate.engine.observer.ConvertFileObserver;
import com.disney.wdpro.mstemplate.utils.FileExt;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsMediaFileConvertor;
import com.meicam.sdk.NvsStreamingContext;
import java.io.File;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ConvertFileManager implements NvsMediaFileConvertor.MeidaFileConvertorCallback, IConvertManager {
    private static final int MAX_PROGRESS = 99;
    private static final String TEMP_NAME = "_meicamTemp";
    private static ConvertFileManager mInstance;
    private final ConvertFileObservable convertFileObservable = new ConvertFileObservable();
    private IConvertManager.ConvertParam mConvertParam;
    private NvsMediaFileConvertor mMediaFileConvert;

    public static abstract class EventListener {
        public void onConvertCancel() {
        }

        public abstract void onConvertFinish(IConvertManager.ConvertParam convertParam, boolean z);
    }

    public static /* synthetic */ void $r8$lambda$ZIx76xj2wzgWNLsANdH8CuG1W_U(ConvertFileManager convertFileManager) {
        IConvertManager.ConvertParam convertParam = convertFileManager.mConvertParam;
        if (convertParam != null && !convertParam.paramMap.isEmpty()) {
            Iterator<Map.Entry<String, IConvertManager.ConvertParam.Param>> it = convertFileManager.mConvertParam.paramMap.entrySet().iterator();
            while (it.hasNext()) {
                FileExt.delete(it.next().getValue().dstFile);
            }
            convertFileManager.mConvertParam = null;
        }
        final ConvertFileObservable convertFileObservable = convertFileManager.convertFileObservable;
        Objects.requireNonNull(convertFileObservable);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.util.ConvertFileManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                convertFileObservable.onConvertCancel();
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$jDY1fhbKQuoraeqPyroqXeEXQJ4(final ConvertFileManager convertFileManager, final boolean z) {
        if (z) {
            IConvertManager.ConvertParam convertParam = convertFileManager.mConvertParam;
            if (convertParam != null && !convertParam.paramMap.isEmpty()) {
                Iterator<Map.Entry<String, IConvertManager.ConvertParam.Param>> it = convertFileManager.mConvertParam.paramMap.entrySet().iterator();
                while (it.hasNext()) {
                    IConvertManager.ConvertParam.Param value = it.next().getValue();
                    if (value.dstFile != null) {
                        File file = new File(value.dstFile);
                        if (FileExt.rename(file, file.getName().replace(TEMP_NAME, ""))) {
                            value.dstFile = value.dstFile.replace(TEMP_NAME, "");
                        }
                    }
                }
            }
        } else {
            convertFileManager.getClass();
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.util.ConvertFileManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ConvertFileManager convertFileManager2 = this.f$0;
                convertFileManager2.convertFileObservable.onConvertFinish(convertFileManager2.mConvertParam, z);
            }
        });
    }

    private ConvertFileManager() {
    }

    private void finishConvert() {
        NvsMediaFileConvertor nvsMediaFileConvertor = this.mMediaFileConvert;
        if (nvsMediaFileConvertor != null) {
            nvsMediaFileConvertor.release();
        }
        this.mMediaFileConvert = null;
    }

    public static String getDestFilePath(String str, String str2) {
        return str2 + File.separator + FileExt.getFileMD5ToString(str);
    }

    public static ConvertFileManager getInstance() {
        if (mInstance == null) {
            mInstance = new ConvertFileManager();
        }
        return mInstance;
    }

    private void handleConvertResult(final boolean z) {
        ThreadUtils.getIoPool().execute(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.util.ConvertFileManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ConvertFileManager.$r8$lambda$jDY1fhbKQuoraeqPyroqXeEXQJ4(this.f$0, z);
            }
        });
    }

    private boolean reconvert() {
        Set<Map.Entry<String, IConvertManager.ConvertParam.Param>> setEntrySet = this.mConvertParam.paramMap.entrySet();
        ArrayList arrayList = new ArrayList();
        if (!setEntrySet.isEmpty()) {
            Iterator<Map.Entry<String, IConvertManager.ConvertParam.Param>> it = setEntrySet.iterator();
            while (it.hasNext()) {
                IConvertManager.ConvertParam.Param value = it.next().getValue();
                if (!value.getIsSuccess() && !value.isReconvertExecute) {
                    arrayList.add(value);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        NvsStreamingContext.getInstance().clearCachedResources(false);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            reconvertBySoft((IConvertManager.ConvertParam.Param) it2.next());
        }
        return true;
    }

    private void reconvertBySoft(IConvertManager.ConvertParam.Param param) {
        NvsAVFileInfo aVFileInfo;
        param.isReconvertExecute = true;
        param.setFinish(false);
        if (this.mMediaFileConvert == null) {
            return;
        }
        String str = param.srcFile;
        long duration = param.toPosition;
        if (duration == -1 && (aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(str)) != null) {
            duration = aVFileInfo.getDuration();
        }
        long j = duration;
        Hashtable<String, Object> configurations = param.getConfigurations();
        if (configurations == null) {
            configurations = new Hashtable<>();
        }
        Hashtable<String, Object> hashtable = configurations;
        hashtable.put(NvsMediaFileConvertor.CONVERTOR_DISABLE_HARDWARE_VIDEO_DECODER, Boolean.TRUE);
        param.taskId = this.mMediaFileConvert.convertMeidaFile(str, param.dstFile, false, param.fromPosition, j, hashtable);
    }

    @Override // com.disney.wdpro.mstemplate.engine.util.IConvertManager
    public void cancelConvert() {
        if (this.mMediaFileConvert == null) {
            return;
        }
        IConvertManager.ConvertParam convertParam = this.mConvertParam;
        if (convertParam != null && !convertParam.paramMap.isEmpty()) {
            Iterator<Map.Entry<String, IConvertManager.ConvertParam.Param>> it = this.mConvertParam.paramMap.entrySet().iterator();
            while (it.hasNext()) {
                this.mMediaFileConvert.cancelTask(it.next().getValue().taskId);
            }
        }
        finishConvert();
        ThreadUtils.getIoPool().execute(new Runnable() { // from class: com.disney.wdpro.mstemplate.engine.util.ConvertFileManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ConvertFileManager.$r8$lambda$ZIx76xj2wzgWNLsANdH8CuG1W_U(this.f$0);
            }
        });
    }

    @Override // com.disney.wdpro.mstemplate.engine.util.IConvertManager
    public void convertFile(IConvertManager.ConvertParam convertParam) {
        NvsAVFileInfo aVFileInfo;
        NvsStreamingContext.getInstance().clearCachedResources(false);
        if (convertParam == null || convertParam.paramMap.isEmpty()) {
            return;
        }
        if (this.mConvertParam != null) {
            cancelConvert();
        }
        if (this.mMediaFileConvert == null) {
            this.mMediaFileConvert = new NvsMediaFileConvertor();
        }
        this.mMediaFileConvert.setMeidaFileConvertorCallback(this, (Handler) null);
        this.mConvertParam = convertParam;
        Iterator<Map.Entry<String, IConvertManager.ConvertParam.Param>> it = convertParam.paramMap.entrySet().iterator();
        while (it.hasNext()) {
            IConvertManager.ConvertParam.Param value = it.next().getValue();
            if (!TextUtils.isEmpty(value.srcFile) && !TextUtils.isEmpty(value.dstFile)) {
                value.dstFile += TEMP_NAME;
                long duration = value.toPosition;
                if (duration == -1 && (aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(value.srcFile)) != null) {
                    duration = aVFileInfo.getDuration();
                }
                long j = duration;
                Hashtable<String, Object> configurations = value.getConfigurations();
                if (configurations == null) {
                    configurations = new Hashtable<>();
                }
                Hashtable<String, Object> hashtable = configurations;
                hashtable.put(NvsMediaFileConvertor.CONVERTOR_DISABLE_HARDWARE_VIDEO_DECODER, Boolean.FALSE);
                value.taskId = this.mMediaFileConvert.convertMeidaFile(value.srcFile, value.dstFile, false, value.fromPosition, j, hashtable);
            }
        }
    }

    @Override // com.meicam.sdk.NvsMediaFileConvertor.MeidaFileConvertorCallback
    public void notifyAudioMuteRage(long j, long j2, long j3) {
    }

    @Override // com.meicam.sdk.NvsMediaFileConvertor.MeidaFileConvertorCallback
    public void onFinish(long j, String str, String str2, int i) {
        IConvertManager.ConvertParam convertParam = this.mConvertParam;
        if (convertParam != null) {
            int size = convertParam.paramMap.size();
            Set<Map.Entry<String, IConvertManager.ConvertParam.Param>> setEntrySet = this.mConvertParam.paramMap.entrySet();
            boolean z = true;
            if (!setEntrySet.isEmpty()) {
                Iterator<Map.Entry<String, IConvertManager.ConvertParam.Param>> it = setEntrySet.iterator();
                boolean isSuccess = true;
                while (it.hasNext()) {
                    IConvertManager.ConvertParam.Param value = it.next().getValue();
                    if (value.taskId == j) {
                        value.setFinish(true);
                        value.setSuccess(i == 0);
                    }
                    if (value.getIsFinish()) {
                        size--;
                    }
                    if (isSuccess) {
                        isSuccess = value.getIsSuccess();
                    }
                }
                z = isSuccess;
            }
            if (size != 0 || reconvert()) {
                return;
            }
            finishConvert();
            handleConvertResult(z);
        }
    }

    @Override // com.meicam.sdk.NvsMediaFileConvertor.MeidaFileConvertorCallback
    public void onProgress(long j, float f) {
        IConvertManager.ConvertParam convertParam = this.mConvertParam;
        if (convertParam == null || convertParam.paramMap.isEmpty()) {
            return;
        }
        int size = this.mConvertParam.paramMap.size();
        int i = (int) (f * 100.0f);
        Set<Map.Entry<String, IConvertManager.ConvertParam.Param>> setEntrySet = this.mConvertParam.paramMap.entrySet();
        if (!setEntrySet.isEmpty()) {
            Iterator<Map.Entry<String, IConvertManager.ConvertParam.Param>> it = setEntrySet.iterator();
            int i2 = i;
            while (it.hasNext()) {
                IConvertManager.ConvertParam.Param value = it.next().getValue();
                if (value.taskId == j) {
                    value.progress = i;
                } else {
                    i2 += value.progress;
                }
            }
            i = i2;
        }
        int i3 = i / size;
        if (i3 > 99) {
            i3 = 99;
        }
        this.convertFileObservable.onConvertProgress(i3);
    }

    @Override // com.disney.wdpro.mstemplate.engine.util.IConvertManager
    public void registerConvertFileObserver(ConvertFileObserver convertFileObserver) {
        if (convertFileObserver != null) {
            this.convertFileObservable.registerObserver(convertFileObserver);
        }
    }

    @Override // com.disney.wdpro.mstemplate.engine.util.IConvertManager
    public void unregisterConvertFileObserver(ConvertFileObserver convertFileObserver) {
        try {
            this.mConvertParam = null;
            if (convertFileObserver != null) {
                this.convertFileObservable.unregisterObserver(convertFileObserver);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
