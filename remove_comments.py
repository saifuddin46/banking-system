import os
import re

def remove_comments(file_path):
    with open(file_path, 'r', encoding='utf-8') as f:
        content = f.read()

    # Remove multi-line comments
    content = re.sub(r'/\*.*?\*/', '', content, flags=re.DOTALL)
    # Remove single-line comments (but not inside strings)
    # This is a simple version, might need refinement if // is in a string
    lines = content.split('\n')
    new_lines = []
    for line in lines:
        # Check if line has // and it's not part of a URL or string
        # For simplicity, we'll just remove anything after // if it's not in a string
        # A more robust way would be to parse the line, but let's try this first
        if '//' in line:
            # Simple check: if // is not preceded by : (like in http://)
            idx = line.find('//')
            if idx > 0 and line[idx-1] != ':':
                line = line[:idx]
            elif idx == 0:
                line = ''
        new_lines.append(line.rstrip())

    # Special handling for JSP/HTML comments if needed
    if file_path.endswith('.jsp'):
        content = '\n'.join(new_lines)
        content = re.sub(r'<%--.*?--%>', '', content, flags=re.DOTALL)
        new_lines = content.split('\n')
    elif file_path.endswith('.html'):
        content = '\n'.join(new_lines)
        content = re.sub(r'<!--.*?-->', '', content, flags=re.DOTALL)
        new_lines = content.split('\n')

    # Remove empty lines if they were just comments
    final_lines = [line for line in new_lines if line.strip()]

    with open(file_path, 'w', encoding='utf-8') as f:
        f.write('\n'.join(final_lines))

def main():
    root_dir = r'c:\Users\Administrator\Documents\saifuddin\banking system\Online-Banking-System-using-Java'
    for root, dirs, files in os.walk(root_dir):
        for file in files:
            if file.endswith(('.java', '.jsp', '.html')):
                print(f"Processing {file}...")
                remove_comments(os.path.join(root, file))

if __name__ == "__main__":
    main()
