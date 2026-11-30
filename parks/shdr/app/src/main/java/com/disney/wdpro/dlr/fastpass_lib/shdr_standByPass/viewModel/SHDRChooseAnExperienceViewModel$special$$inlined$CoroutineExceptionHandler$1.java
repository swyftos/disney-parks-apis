package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.io.IOException;
import java.text.ParseException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRChooseAnExperienceViewModel$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRChooseAnExperienceViewModel$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ SHDRChooseAnExperienceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHDRChooseAnExperienceViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel) {
        super(key);
        this.this$0 = sHDRChooseAnExperienceViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext context, Throwable exception) {
        if (exception instanceof ParseException) {
            ExceptionHandler.parse((ParseException) exception).handleException();
        } else if (exception instanceof IOException) {
            ExceptionHandler.io((IOException) exception).handleException();
        } else if (exception instanceof NullPointerException) {
            ExceptionHandler.nullPointer((NullPointerException) exception).handleException();
        } else if (exception instanceof Exception) {
            ExceptionHandler.normal((Exception) exception).handleException();
        }
        this.this$0._endPullRefresh.setValue(Unit.INSTANCE);
        this.this$0._showErrorBanner.setValue(new SHDRErrorBanner(this.this$0.commonAcp.getErrorBannerTitle(), this.this$0.commonAcp.getErrorBannerMessage(), null, 4, null));
    }
}
