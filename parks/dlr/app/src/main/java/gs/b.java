package gs;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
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
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000  2\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\u0006\u0010\u0011\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0012j\b\u0012\u0004\u0012\u00020\n`\u00142\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lgs/b;", "Lgs/a;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;)V", StringUtils.EMPTY, "imageName", StringUtils.EMPTY, "c", "(Ljava/lang/String;)V", StringUtils.EMPTY, "Ljava/io/File;", "b", "(Ljava/util/List;)V", "version", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fwImage", "a", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/analytics/o;", "kotlin.jvm.PlatformType", "applicationContext", "Landroid/content/Context;", "fwImageFolderPath", "Ljava/lang/String;", "Companion", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMbpFirmwareFileSystemDatasource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpFirmwareFileSystemDatasource.kt\ncom/disney/wdpro/hawkeye/domain/mbp/update/datasource/HawkeyeMbpFirmwareFileSystemDatasourceImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n27#2,5:79\n3919#3:84\n4434#3,2:85\n1869#4,2:87\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpFirmwareFileSystemDatasource.kt\ncom/disney/wdpro/hawkeye/domain/mbp/update/datasource/HawkeyeMbpFirmwareFileSystemDatasourceImpl\n*L\n47#1:79,5\n67#1:84\n67#1:85,2\n70#1:87,2\n*E\n"})
public final class b implements a {

    @NotNull
    private static final String FW_IMAGE_FOLDER_PATH = "fw_images";

    @NotNull
    private static final String FW_IMAGE_NAME = "fw_mbp_v{version}.gbl";

    @NotNull
    private static final String FW_VERSION_PLACEHOLDER = "{version}";
    private final Context applicationContext;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final String fwImageFolderPath;

    public b(@NotNull Context context, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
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

    private final void b(List<? extends File> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    private final void c(String imageName) {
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
        b(arrayList);
    }

    @Override // gs.a
    @Nullable
    public Object a(@NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super Result<Unit>> continuation) {
        o oVar = this.crashHelper;
        try {
            String strReplace$default = StringsKt.replace$default(FW_IMAGE_NAME, FW_VERSION_PLACEHOLDER, str, false, 4, (Object) null);
            String str2 = this.fwImageFolderPath + "/" + strReplace$default;
            c(strReplace$default);
            File file = new File(str2);
            file.createNewFile();
            FilesKt.writeBytes(file, bArr);
            return new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }

    @Override // gs.a
    @Nullable
    public Object get(@NotNull String str, @NotNull Continuation<? super Result<byte[]>> continuation) {
        File file = new File(this.fwImageFolderPath + "/" + StringsKt.replace$default(FW_IMAGE_NAME, FW_VERSION_PLACEHOLDER, str, false, 4, (Object) null));
        return file.exists() ? new Result.Success(FilesKt.readBytes(file)) : new Result.Failure(new NoSuchFileException(file, (File) null, (String) null, 6, (DefaultConstructorMarker) null));
    }
}
