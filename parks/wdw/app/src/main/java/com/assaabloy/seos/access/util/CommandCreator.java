package com.assaabloy.seos.access.util;

import com.assaabloy.seos.access.commands.Command;

/* JADX INFO: loaded from: classes13.dex */
public interface CommandCreator<T, R> {
    Command<T> create(R r);
}
