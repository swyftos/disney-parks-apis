package ui;

import android.graphics.Rect;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J¢\u0001\u0010\u0013\u001a\u00020\u00102\u008c\u0001\u0010\u0012\u001a\u0087\u0001\b\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lui/b;", "Lui/d;", "Lkotlin/Function6;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ParameterName;", "name", "itemCount", "processedItemCount", ResidentOffersDataFactory.EMPTY_STRING, "Lui/e;", "itemsToProcess", "Landroid/graphics/Rect;", "pageRect", ResidentOffersDataFactory.EMPTY_STRING, "isLastPage", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "scrollerCallback", "b", "(Lkotlin/jvm/functions/Function6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "()Landroid/graphics/Rect;", "scrollableRect", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface b extends d {
    @NotNull
    Rect a();

    @Nullable
    Object b(Function6<? super Integer, ? super Integer, ? super List<e>, ? super Rect, ? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function6, Continuation<? super Unit> continuation);
}
