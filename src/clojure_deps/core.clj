(ns clojure-deps.core
  (:require [ring.adapter.jetty :as jetty]
            [reitit.ring :as ring])
  (:gen-class))

(def app
  (ring/ring-handler
   (ring/router
    ["/" {:get (fn [_] {:status 200 :headers {} :body "Hello World"})}])))

(defn -main [& args]
  (jetty/run-jetty app {:port 3000 :host "0.0.0.0" :join? false}))
