package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource;

import android.content.Context;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt;
import kotlin.io.NoSuchFileException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeMbpFirmwareFileSystemDatasource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0012J.\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u000ej\b\u0012\u0004\u0012\u00020\u0014`\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\fH\u0002J\u0012\u0010\u0019\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasourceImpl;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasource;", "context", "Landroid/content/Context;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/CrashHelper;)V", "applicationContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "fwImageFolderPath", "", "get", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "version", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "fwImage", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeOldImageIfNeeded", "imageName", "deleteAll", "", "Ljava/io/File;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeMbpFirmwareFileSystemDatasource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpFirmwareFileSystemDatasource.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasourceImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n27#2,5:81\n3829#3:86\n4344#3,2:87\n1863#4,2:89\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpFirmwareFileSystemDatasource.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/datasource/HawkeyeMbpFirmwareFileSystemDatasourceImpl\n*L\n47#1:81,5\n67#1:86\n67#1:87,2\n71#1:89,2\n*E\n"})
public final class HawkeyeMbpFirmwareFileSystemDatasourceImpl implements HawkeyeMbpFirmwareFileSystemDatasource {
    private final Context applicationContext;
    private final CrashHelper crashHelper;
    private final String fwImageFolderPath;

    public HawkeyeMbpFirmwareFileSystemDatasourceImpl(Context context, CrashHelper crashHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        this.crashHelper = crashHelper;
        Context applicationContext = context.getApplicationContext();
        this.applicationContext = applicationContext;
        String str = applicationContext.getFilesDir().getPath() + "/fw_images";
        this.fwImageFolderPath = str;
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdir();
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource
    public Object get(String str, Continuation<? super Result<byte[]>> continuation) {
        File file = new File(this.fwImageFolderPath + "/" + StringsKt.replace$default("fw_mbp_v{version}.gbl", "{version}", str, false, 4, (Object) null));
        if (file.exists()) {
            return new Result.Success(FilesKt.readBytes(file));
        }
        return new Result.Failure(new NoSuchFileException(file, (File) null, (String) null, 6, (DefaultConstructorMarker) null));
    }

    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.datasource.HawkeyeMbpFirmwareFileSystemDatasource
    public Object save(String str, byte[] bArr, Continuation<? super Result<Unit>> continuation) {
        CrashHelper crashHelper = this.crashHelper;
        try {
            String strReplace$default = StringsKt.replace$default("fw_mbp_v{version}.gbl", "{version}", str, false, 4, (Object) null);
            String str2 = this.fwImageFolderPath + "/" + strReplace$default;
            removeOldImageIfNeeded(strReplace$default);
            DLog.d("*** Saving file " + str2, new Object[0]);
            File file = new File(str2);
            file.createNewFile();
            FilesKt.writeBytes(file, bArr);
            return new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            crashHelper.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    private final void removeOldImageIfNeeded(String imageName) {
        File[] fileArrListFiles = new File(this.fwImageFolderPath).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (!Intrinsics.areEqual(file.getName(), imageName)) {
                arrayList.add(file);
            }
        }
        deleteAll(arrayList);
    }

    private final void deleteAll(List<? extends File> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }
}
