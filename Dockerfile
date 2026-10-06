#utilise tomcat 10 et java 21
FROM tomcat:10.1-jdk21
#supprimer les apps par defaut
RUN rm -rf /user/local/tomcat/webapps/ROOT
#copier les fichiers .war généré par maven dans tomcat
#le renomer a ROOT.war le configure en tant que app par défaut
COPY target/*.war /usr/local/tomcat/webapps/ROOT.war
#rendre le port web accessible
EXPOSE 8080
#démarrer le serveur tomcat
CMD ["catalina.sh", "run"]
#