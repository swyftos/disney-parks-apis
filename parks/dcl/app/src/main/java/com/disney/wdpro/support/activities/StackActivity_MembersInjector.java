package com.disney.wdpro.support.activities;

import com.disney.wdpro.commons.Time;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StackActivity_MembersInjector implements MembersInjector<StackActivity> {
    public static void injectTime(StackActivity instance, Time time) {
        instance.time = time;
    }
}
