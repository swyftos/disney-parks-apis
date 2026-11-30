package com.disney.wdpro.glimmer.service;

import android.content.Context;
import com.disney.wdpro.commons.ResponseEvent;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface GlimmerService {

    public static final class BindTicketEvent extends ResponseEvent {
    }

    public static final class IntroVideoResponseEvent extends ResponseEvent {
    }

    public static final class UserSharaPostEvent extends ResponseEvent {
    }

    public static final class UserShareEvent extends ResponseEvent {
    }

    public static final class UserStarStatusEvent extends ResponseEvent {
    }

    public static final class UserTicketListEvent extends ResponseEvent {
    }

    Object bindTicket(String str, Continuation continuation);

    Object getIntroVideoInfo(Continuation continuation);

    Object getUserStarStatus(Context context, Function0 function0, Continuation continuation);

    Object getUserTicketList(Function0 function0, Continuation continuation);

    Object shareGlimmerUser(Function0 function0, Continuation continuation);

    Object sharePosterData(String str, Function0 function0, Continuation continuation);
}
