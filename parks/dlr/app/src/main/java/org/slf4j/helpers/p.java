package org.slf4j.helpers;

import java.util.Deque;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class p {
    final ThreadLocal<Map<String, Deque<String>>> a = new ThreadLocal<>();
}
