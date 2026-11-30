package com.pichillilorenzo.flutter_inappwebview_android;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3be4532bace7c55c13e5318bfcf038bc87d143fe8a84a129e2905f9840de62f8 */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ISettings<T> {
    Map<String, Object> getRealSettings(T t);

    ISettings<T> parse(Map<String, Object> map);

    Map<String, Object> toMap();
}
