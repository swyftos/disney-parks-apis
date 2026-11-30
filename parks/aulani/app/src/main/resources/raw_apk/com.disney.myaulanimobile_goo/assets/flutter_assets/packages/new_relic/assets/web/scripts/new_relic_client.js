// New Relics RUM browser wrapper, New Relics Browser API:
// https://docs.newrelic.com/docs/browser/new-relic-browser/browser-agent-spa-api
(function () {
  "use strict";

  if (!window.newrelic) {
    throw new Error(
      "newRelicClientServiceTrackError: newrelic script is missing. See shared_flutter_new_relic README for more information."
    );
  } else {
    var newRelic = newrelic;
    var noticeError = newRelic.noticeError;
    var pageAction = newRelic.addPageAction;

    window.newRelicClientNoticeHttpTransaction = function (
      bytesReceived,
      bytesSent,
      endTime,
      method,
      startTime,
      statusCode,
      url
    ) {
      pageAction("noticeHttpTransaction", {
        bytesReceived: bytesReceived,
        bytesSent: bytesSent,
        endTime: endTime,
        method: method,
        startTime: startTime,
        statusCode: statusCode,
        url: url.substring(0, 255),
      });
    };

    window.newRelicClientNoticeNetworkFailure = function (
      endTime,
      errorString,
      method,
      startTime,
      url
    ) {
      noticeError(new Error(errorString), {
        endTime: endTime,
        method: method,
        type: "noticeNetworkFailure",
        startTime: startTime,
        url: url.substring(0, 255),
      });
    };

    window.newRelicClientRecordCustomEvent = function (
      eventType,
      name,
      attributes
    ) {
      if (attributes) {
        pageAction(
          name,
          Object.assign({ type: eventType }, JSON.parse(attributes))
        );
      }
      pageAction(name, { type: eventType });
    };

    window.newRelicClientRecordError = function (name, attributes) {
      if (attributes) {
        noticeError(
          new Error("newRelicClientRecordError: " + name),
          JSON.parse(attributes),
        );
      }
      noticeError(new Error("newRelicClientRecordError: " + name));
    };

    window.newRelicClientRecordException = function (exception, attributes) {
      noticeError(
        exception,
        JSON.parse(attributes),
      );
    };

    window.newRelicClientSetAttribute = function (name, value) {
      var eventSent = true;
      try {
        var interaction = newrelic.interaction();

        interaction.setAttribute(name, value);
        interaction.save();
      } catch (e) {
        eventSent = false;
      }

      return eventSent;
    };

    window.newRelicClientSetUserId = function (userId) {
      userId = userId || "";

      var eventSent = true;
      try {
        var interaction = newrelic.interaction();

        interaction.setAttribute("userId", userId);
        interaction.save();
      } catch (e) {
        eventSent = false;
      }

      return eventSent;
    };
  }
})();