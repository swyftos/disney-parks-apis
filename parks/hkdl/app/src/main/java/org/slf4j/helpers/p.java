package org.slf4j.helpers;

import java.util.Deque;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class p {
    final ThreadLocal<Map<String, Deque<String>>> a = new ThreadLocal<>();
}
