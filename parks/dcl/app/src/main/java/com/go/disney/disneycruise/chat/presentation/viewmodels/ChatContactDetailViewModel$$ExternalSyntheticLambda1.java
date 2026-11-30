package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ChatContactDetailViewModel$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ ChatMessageRepository f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.f$0.getChatMessages((String) obj);
    }
}
