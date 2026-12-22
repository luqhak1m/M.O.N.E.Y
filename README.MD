Prerequisites
brew install --cask temurin@25     # Java 25 (LTS)
brew install maven                 # build tool
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 25)' >> ~/.zshrc

Project init (one-time, already done; useful as a record)
mvn archetype:generate -DarchetypeArtifactId=maven-archetype-quickstart \
  -DgroupId=com.moonjtech.money -DartifactId=money -DinteractiveMode=false

Everyday commands (run inside money/)
mvn compile                     # turn .java into .class
mvn clean test                  # wipe target/, rebuild, run all tests
mvn compile exec:java -Dexec.mainClass=com.moonjtech.money.App   # run the server on :7070