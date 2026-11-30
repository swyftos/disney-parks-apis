package com.disney.wdpro.eservices_ui.resort.domain;

import android.graphics.Bitmap;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J(\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\t0\u00032\u0006\u0010\u000b\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/PdfController;", "", "openPdfFile", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "", "file", "Ljava/io/File;", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderPage", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "index", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeRenderer", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PdfController {
    @Nullable
    Object closeRenderer(@NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object openPdfFile(@NotNull File file, @NotNull Continuation<? super Result<Integer>> continuation);

    @Nullable
    Object renderPage(int i, @NotNull Continuation<? super Result<Pair<Bitmap, Integer>>> continuation);
}
