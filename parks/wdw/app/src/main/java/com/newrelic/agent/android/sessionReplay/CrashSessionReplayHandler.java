package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.crash.Crash;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.t;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes4.dex */
public class CrashSessionReplayHandler {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final AgentConfiguration agentConfiguration;

    public CrashSessionReplayHandler(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
    }

    public static /* synthetic */ boolean a(String str, File file) {
        return file.isFile() && !file.getName().contains(str);
    }

    public static /* synthetic */ boolean b(String str, File file) {
        return file.isFile() && file.getName().matches(str);
    }

    private Map<String, Object> buildSessionAttributes(Crash crash) {
        HashMap map = new HashMap();
        Set<AnalyticsAttribute> sessionAttributes = crash.getSessionAttributes();
        if (sessionAttributes != null) {
            for (AnalyticsAttribute analyticsAttribute : sessionAttributes) {
                if ("sessionId".equals(analyticsAttribute.getName())) {
                    map.put(analyticsAttribute.getName(), analyticsAttribute.getStringValue());
                }
            }
        }
        return map;
    }

    public static /* synthetic */ void c(CrashSessionReplayHandler crashSessionReplayHandler, com.newrelic.com.google.gson.h hVar, AtomicReference atomicReference, AtomicReference atomicReference2, String str) {
        crashSessionReplayHandler.getClass();
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        crashSessionReplayHandler.processSessionReplayLine(str, hVar, atomicReference, atomicReference2);
    }

    private void cleanupOldSessionReplayFiles() {
        File sessionReplayDataStore = getSessionReplayDataStore();
        final String sessionID = this.agentConfiguration.getSessionID();
        for (File file : (Set) Streams.list(sessionReplayDataStore).filter(new Predicate() { // from class: com.newrelic.agent.android.sessionReplay.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CrashSessionReplayHandler.a(sessionID, (File) obj);
            }
        }).collect(Collectors.toSet())) {
            if (!file.delete()) {
                log.warn("Failed to delete old session replay file: " + file.getName());
            }
        }
    }

    private String extractSessionId(Crash crash) {
        Set<AnalyticsAttribute> sessionAttributes = crash.getSessionAttributes();
        if (sessionAttributes == null) {
            return null;
        }
        for (AnalyticsAttribute analyticsAttribute : sessionAttributes) {
            if ("sessionId".equals(analyticsAttribute.getName())) {
                return analyticsAttribute.getStringValue();
            }
        }
        return null;
    }

    private File getSessionReplayDataStore() {
        return new File(System.getProperty("java.io.tmpdir", "/tmp"), Constants.SessionReplay.SESSION_REPLAY_DATA_DIR).getAbsoluteFile();
    }

    private void processSessionReplayFiles(String str, Map<String, Object> map, Crash crash) {
        File sessionReplayDataStore = getSessionReplayDataStore();
        final String str2 = String.format(Locale.getDefault(), Constants.SessionReplay.SESSION_REPLAY_FILE_MASK, str, "tmp");
        for (File file : (Set) Streams.list(sessionReplayDataStore).filter(new Predicate() { // from class: com.newrelic.agent.android.sessionReplay.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CrashSessionReplayHandler.b(str2, (File) obj);
            }
        }).collect(Collectors.toSet())) {
            log.info("CrashSessionReplayHandler: Found Session Replay Data for Crash [" + crash.getUuid().toString() + "]");
            processSessionReplayFile(file, map);
        }
    }

    public void handleCrashSessionReplay(Crash crash) {
        if (!this.agentConfiguration.getSessionReplayConfiguration().isEnabled()) {
            log.debug("Session replay is disabled, skipping crash session replay handling");
            return;
        }
        if (crash == null) {
            log.warn("Cannot handle session replay for null crash");
            return;
        }
        String strExtractSessionId = extractSessionId(crash);
        if (strExtractSessionId == null || strExtractSessionId.isEmpty()) {
            log.debug("No session ID found in crash, skipping session replay handling");
        } else {
            processSessionReplayFiles(strExtractSessionId, buildSessionAttributes(crash), crash);
            cleanupOldSessionReplayFiles();
        }
    }

    void processSessionReplayFile(File file, Map<String, Object> map) {
        final com.newrelic.com.google.gson.h hVar = new com.newrelic.com.google.gson.h();
        final AtomicReference atomicReference = new AtomicReference(0L);
        final AtomicReference atomicReference2 = new AtomicReference(0L);
        try {
            BufferedReader bufferedReaderNewBufferedFileReader = Streams.newBufferedFileReader(file);
            try {
                bufferedReaderNewBufferedFileReader.lines().forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.a
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        CrashSessionReplayHandler.c(this.a, hVar, atomicReference, atomicReference2, (String) obj);
                    }
                });
                bufferedReaderNewBufferedFileReader.close();
                if (hVar.isEmpty() || map == null) {
                    return;
                }
                HashMap map2 = new HashMap(map);
                map2.put(Constants.SessionReplay.FIRST_TIMESTAMP, atomicReference.get());
                map2.put(Constants.SessionReplay.LAST_TIMESTAMP, atomicReference2.get());
                SessionReplayReporter.reportSessionReplayData(hVar.toString().getBytes(), map2);
            } catch (Throwable th) {
                if (bufferedReaderNewBufferedFileReader != null) {
                    try {
                        bufferedReaderNewBufferedFileReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            log.error("Error reading session replay file: " + file.getName(), e);
        }
    }

    void processSessionReplayLine(String str, com.newrelic.com.google.gson.h hVar, AtomicReference<Long> atomicReference, AtomicReference<Long> atomicReference2) {
        try {
            com.newrelic.com.google.gson.n nVar = (com.newrelic.com.google.gson.n) new com.newrelic.com.google.gson.e().j(str, com.newrelic.com.google.gson.n.class);
            if (nVar.v(AnalyticsAttribute.TYPE_ATTRIBUTE) && (nVar.u(AnalyticsAttribute.TYPE_ATTRIBUTE).d() == 2 || nVar.u(AnalyticsAttribute.TYPE_ATTRIBUTE).d() == 3)) {
                updateTimestamps(nVar, atomicReference, atomicReference2);
            }
            hVar.q(nVar);
        } catch (t e) {
            log.error("Invalid JSON entry skipped [" + str + "]", e);
        }
    }

    void updateTimestamps(com.newrelic.com.google.gson.n nVar, AtomicReference<Long> atomicReference, AtomicReference<Long> atomicReference2) {
        if (nVar.v(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE)) {
            long jI = nVar.u(AnalyticsAttribute.EVENT_TIMESTAMP_ATTRIBUTE).i();
            if (atomicReference.get().longValue() == 0 && atomicReference2.get().longValue() == 0) {
                atomicReference.set(Long.valueOf(jI));
                atomicReference2.set(Long.valueOf(jI));
            } else if (jI > atomicReference2.get().longValue()) {
                atomicReference2.set(Long.valueOf(jI));
            } else if (jI < atomicReference.get().longValue()) {
                atomicReference.set(Long.valueOf(jI));
            }
        }
    }
}
