package com.newrelic.agent.android.sessionReplay;

import android.app.Application;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouch;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.NamedThreadFactory;
import com.newrelic.com.google.gson.Gson;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class SessionReplayFileManager {
    private static final String TAG = "SessionReplayFileManager";
    private static Gson gson;
    protected static File workingSessionReplayFile;
    private final SessionReplayProcessor processor;
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    static File sessionReplayDataStore = new File(System.getProperty("java.io.tmpdir", "/tmp"), Constants.SessionReplay.SESSION_REPLAY_DATA_DIR).getAbsoluteFile();
    protected static AtomicReference<BufferedWriter> workingSessionReplayFileWriter = new AtomicReference<>(null);
    static int POOL_SIZE = Math.max(2, Runtime.getRuntime().availableProcessors() / 4);
    private static final ThreadPoolExecutor fileWriteExecutor = new ThreadPoolExecutor(2, POOL_SIZE, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("SessionReplayFileWriter"));

    public SessionReplayFileManager(SessionReplayProcessor sessionReplayProcessor) {
        this.processor = sessionReplayProcessor;
    }

    public static void initialize(Application application) {
        if (application == null) {
            log.error("Cannot initialize with null application");
            return;
        }
        gson = new Gson();
        File cacheDir = application.getCacheDir();
        if (!cacheDir.isDirectory() || !cacheDir.exists() || !cacheDir.canWrite()) {
            log.error("Cache directory is not available or writable");
            return;
        }
        File file = new File(cacheDir, Constants.SessionReplay.SESSION_REPLAY_DATA_DIR);
        sessionReplayDataStore = file;
        file.mkdirs();
        initializeFileWriter();
    }

    private static void initializeFileWriter() {
        try {
            new Callable() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayFileManager$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return SessionReplayFileManager.$r8$lambda$ab0vUplrJkIlJsYg2BMYC00uMTI();
                }
            }.call();
        } catch (Exception e) {
            log.error("Failed to initialize file writer", e);
        }
    }

    public static /* synthetic */ Void $r8$lambda$ab0vUplrJkIlJsYg2BMYC00uMTI() {
        try {
            workingSessionReplayFile = getWorkingSessionReplayFile();
            workingSessionReplayFileWriter.set(new BufferedWriter(new FileWriter(workingSessionReplayFile)));
            log.debug("Initialized session replay file: " + workingSessionReplayFile.getAbsolutePath());
            return null;
        } catch (IOException e) {
            log.error("Error initializing session replay file", e);
            return null;
        }
    }

    public void addFrameToFile(final List<RRWebEvent> list) {
        submitFileWriteTask(new Callable<Void>() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayFileManager.1
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    if (SessionReplayFileManager.workingSessionReplayFileWriter.get() != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            SessionReplayFileManager.workingSessionReplayFileWriter.get().write(SessionReplayFileManager.gson.toJson((RRWebEvent) it.next()));
                            SessionReplayFileManager.workingSessionReplayFileWriter.get().newLine();
                        }
                    }
                    BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                    if (bufferedWriter == null) {
                        return null;
                    }
                    bufferedWriter.flush();
                    return null;
                } catch (IOException e) {
                    SessionReplayFileManager.log.error("Error writing frame to file", e);
                    return null;
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.newrelic.agent.android.sessionReplay.SessionReplayFileManager$2, reason: invalid class name */
    class AnonymousClass2 implements Callable<Void> {
        final /* synthetic */ TouchTracker val$touchTracker;

        AnonymousClass2(TouchTracker touchTracker) {
            this.val$touchTracker = touchTracker;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            try {
                if (SessionReplayFileManager.workingSessionReplayFileWriter.get() != null) {
                    this.val$touchTracker.processTouchData().forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayFileManager$2$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            SessionReplayFileManager.AnonymousClass2.m1057$r8$lambda$KPWQ9BffCGwleecZmwRMoy2mgA((RRWebTouch) obj);
                        }
                    });
                }
                BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                if (bufferedWriter == null) {
                    return null;
                }
                bufferedWriter.flush();
                return null;
            } catch (IOException e) {
                SessionReplayFileManager.log.error("Error writing touch data to file", e);
                return null;
            }
        }

        /* JADX INFO: renamed from: $r8$lambda$KPWQ9BffCGwleecZmw-RMoy2mgA, reason: not valid java name */
        public static /* synthetic */ void m1057$r8$lambda$KPWQ9BffCGwleecZmwRMoy2mgA(RRWebTouch rRWebTouch) {
            try {
                SessionReplayFileManager.workingSessionReplayFileWriter.get().write(SessionReplayFileManager.gson.toJson(rRWebTouch));
                SessionReplayFileManager.workingSessionReplayFileWriter.get().newLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void addTouchToFile(TouchTracker touchTracker) {
        submitFileWriteTask(new AnonymousClass2(touchTracker));
    }

    public void clearWorkingFileWhileRunningSession() {
        submitFileWriteTask(new Callable<Void>() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayFileManager.3
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                    if (bufferedWriter != null) {
                        bufferedWriter.flush();
                        SessionReplayFileManager.workingSessionReplayFileWriter.set(null);
                    }
                    File file = SessionReplayFileManager.workingSessionReplayFile;
                    if (file != null && file.exists()) {
                        new FileWriter(SessionReplayFileManager.workingSessionReplayFile, false).close();
                    }
                    if (SessionReplayFileManager.workingSessionReplayFile != null) {
                        SessionReplayFileManager.workingSessionReplayFileWriter.set(new BufferedWriter(new FileWriter(SessionReplayFileManager.workingSessionReplayFile, true)));
                    }
                } catch (IOException e) {
                    SessionReplayFileManager.log.error("Error clearing working session replay file", e);
                }
                return null;
            }
        });
    }

    public void clearWorkingFile() {
        submitFileWriteTask(new Callable<Void>() { // from class: com.newrelic.agent.android.sessionReplay.SessionReplayFileManager.4
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                    if (bufferedWriter != null) {
                        bufferedWriter.flush();
                        bufferedWriter.close();
                    }
                    File file = SessionReplayFileManager.workingSessionReplayFile;
                    if (file != null && file.exists() && !SessionReplayFileManager.workingSessionReplayFile.delete()) {
                        SessionReplayFileManager.log.warn("Failed to delete working session replay file");
                    }
                    SessionReplayFileManager.log.debug("Created new session replay file: " + SessionReplayFileManager.workingSessionReplayFile.getAbsolutePath());
                    return null;
                } catch (IOException e) {
                    SessionReplayFileManager.log.error("Error clearing working session replay file", e);
                    return null;
                }
            }
        });
    }

    static File getWorkingSessionReplayFile() throws IOException {
        File file = new File(sessionReplayDataStore, String.format(Locale.getDefault(), Constants.SessionReplay.SESSION_REPLAY_FILE_MASK, AgentConfiguration.getInstance().getSessionID(), "tmp"));
        file.getParentFile().mkdirs();
        if (!file.exists()) {
            file.createNewFile();
        }
        file.setLastModified(System.currentTimeMillis());
        return file;
    }

    private void submitFileWriteTask(Callable<Void> callable) {
        try {
            fileWriteExecutor.submit(callable);
        } catch (Exception e) {
            log.error("Failed to submit file write task", e);
        }
    }

    public static void shutdown() {
        try {
            BufferedWriter bufferedWriter = workingSessionReplayFileWriter.get();
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                bufferedWriter.close();
                workingSessionReplayFileWriter.set(null);
            }
        } catch (Exception e) {
            log.error("Error during shutdown", e);
        }
    }
}
