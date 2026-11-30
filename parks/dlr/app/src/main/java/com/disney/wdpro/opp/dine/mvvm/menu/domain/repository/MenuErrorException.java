package com.disney.wdpro.opp.dine.mvvm.menu.domain.repository;

import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.gating.MenuGatingError;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000eR8\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\u0010\u0011\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MenuErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "throwable", "<init>", "(Ljava/lang/Integer;Ljava/lang/Throwable;)V", "Ljava/lang/Integer;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/httpclient/h0$a;", "value", "menuGatingErrors", "Ljava/util/List;", "getMenuGatingErrors", "()Ljava/util/List;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInvalidParametersErrorCode", "()Z", "isOrdersDisabled", "isMenuGating", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuErrorException.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuErrorException.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MenuErrorException\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n1761#2,3:51\n*S KotlinDebug\n*F\n+ 1 MenuErrorException.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MenuErrorException\n*L\n46#1:51,3\n*E\n"})
public final class MenuErrorException extends Exception {
    public static final int $stable = 8;

    @Nullable
    private final Integer errorCode;

    @Nullable
    private List<? extends h0.a> menuGatingErrors;

    @Nullable
    private final Throwable throwable;

    public MenuErrorException(@Nullable Integer num, @Nullable Throwable th) {
        super(th);
        this.errorCode = num;
        this.throwable = th;
        if ((th instanceof j0) && (((j0) th).getServiceError() instanceof i0)) {
            Object serviceError = ((j0) th).getServiceError();
            i0 i0Var = serviceError instanceof i0 ? (i0) serviceError : null;
            this.menuGatingErrors = i0Var != null ? i0Var.getErrors() : null;
        }
    }

    @Nullable
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final List<? extends h0.a> getMenuGatingErrors() {
        return this.menuGatingErrors;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final boolean isInvalidParametersErrorCode() {
        Integer num = this.errorCode;
        return num != null && 104 == num.intValue();
    }

    public final boolean isMenuGating() {
        List<? extends h0.a> list;
        List<? extends h0.a> list2 = this.menuGatingErrors;
        if (list2 == null || list2.isEmpty() || (list = this.menuGatingErrors) == null) {
            return false;
        }
        List<? extends h0.a> list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return false;
        }
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            if (MenuGatingError.getErrorTypeList().contains(((h0.a) it.next()).getTypeId())) {
                return true;
            }
        }
        return false;
    }

    public final boolean isOrdersDisabled() {
        Integer num = this.errorCode;
        return num != null && 103 == num.intValue();
    }
}
