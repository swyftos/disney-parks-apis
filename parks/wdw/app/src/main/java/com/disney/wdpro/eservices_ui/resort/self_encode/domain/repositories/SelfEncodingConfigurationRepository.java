package com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories;

import com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.models.SelfEncodeConfigurationModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingConfigurationRepository;", "", "getConfiguration", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/data/remote/models/SelfEncodeConfigurationModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SelfEncodingConfigurationRepository {
    @Nullable
    Object getConfiguration(@NotNull Continuation<? super SelfEncodeConfigurationModel> continuation);
}
